package anvdmal.haircare;

import anvdmal.haircare.entity.*;
import anvdmal.haircare.repository.impl.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class HairDataInit implements CommandLineRunner {
    private final ServiceCategoryRepository careCategoryRepository;
    private final HairTypeRepository hairTypeRepository;
    private final HairLengthRepository hairLengthRepository;
    private final HairDensityRepository hairDensityRepository;
    private final ClientRepository clientRepository;
    private final AppointmentRepository appointmentRepository;
    private final CareServiceRepository careServiceRepository;

    public HairDataInit(ServiceCategoryRepository careCategoryRepository, HairTypeRepository hairTypeRepository, HairLengthRepository hairLengthRepository, HairDensityRepository hairDensityRepository, ClientRepository clientRepository, AppointmentRepository appointmentRepository, CareServiceRepository careServiceRepository) {
        this.careCategoryRepository = careCategoryRepository;
        this.hairTypeRepository = hairTypeRepository;
        this.hairLengthRepository = hairLengthRepository;
        this.hairDensityRepository = hairDensityRepository;
        this.clientRepository = clientRepository;
        this.appointmentRepository = appointmentRepository;
        this.careServiceRepository = careServiceRepository;
    }

    @Override
    public void run(String... args) {
        if (databaseAlreadyInitialized()) {
            System.out.println("Данные уже инициализированы");
            return;
        }

        initCategories();
        initHairData();
        initServices();
        initClient();
        checkActiveAppointments();

        System.out.println("Данные успешно инициализированы");
    }

    private boolean databaseAlreadyInitialized() {
        return careCategoryRepository.count() > 0 &&
               hairTypeRepository.count() > 0 &&
               hairLengthRepository.count() > 0 &&
               hairDensityRepository.count() > 0 &&
               careServiceRepository.count() > 0 &&
               clientRepository.count() > 0;
    }

    private ServiceCategory restorationCategory;
    
    private void initCategories() {
        List<String> categories = List.of("Восстановление", "Уход за волосами", "Стрижка", "Окрашивание", "Уход за кожей головы");
        for (String categoryName : categories) {
            ServiceCategory category = careCategoryRepository.create(new ServiceCategory(categoryName));
            if ("Восстановление".equals(categoryName)) {
                restorationCategory = category;
            }
        }
    }

    private void initHairData() {
        List<String> types = List.of("Прямые", "Волнистые", "Кудрявые", "Вьющиеся");
        for (String typeName : types) {
            hairTypeRepository.create(new HairType(typeName));
        }

        List<String> lengths = List.of("Короткие (0-20 см)", "Средние (21-40 см)", "Длинные (41-60 см)", "Очень длинные (61+ см)");
        for (String lengthName : lengths) {
            hairLengthRepository.create(new HairLength(lengthName));

        }

        List<String> densities = List.of("Редкие", "Нормальные", "Густые");
        for (String density : densities) {
            hairDensityRepository.create(new HairDensity(density));

        }
    }

    private void initServices() {
        if (restorationCategory == null) {
            System.err.println("Ошибка: категория 'Восстановление' не создана");
            return;
        }
        
        System.out.println("Создаю услуги");
        CareService keratin = new CareService("Кератиновое выпрямление", 3500, 120);
        keratin.setCategory(restorationCategory);
        careServiceRepository.create(keratin);
        
        CareService oil = new CareService("Комплексное восстановление маслами", 2000, 60);
        oil.setCategory(restorationCategory);
        careServiceRepository.create(oil);
    }

    private void initClient() {
        Client newClient = new Client("ayana@mail.ru", "yanayana", "Яна");
        clientRepository.create(newClient);
        System.out.println("NEW CLIENT ID: " + newClient.getId());
    }

    private void checkActiveAppointments() {
        List<Appointment> activeAppointments = appointmentRepository.findAll()
                .stream().filter(Appointment::isActive).toList();
        for (Appointment a : activeAppointments) {
            a.setActive(false);
            if (a.getStartTime().isBefore(LocalDateTime.now())) appointmentRepository.update(a);
        }
    }
}