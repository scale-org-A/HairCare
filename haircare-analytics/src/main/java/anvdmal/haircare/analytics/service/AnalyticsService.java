package anvdmal.haircare.analytics.service;

import anvdmal.haircare.events.*;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class AnalyticsService {
    private long totalCalculations = 0;
    private long totalAppointments = 0;
    private long totalCancellations = 0;

    public void onCalculated(CalculatedEvent event) {
        totalCalculations++;
    }

    public void onAppointmentCreated(AppointmentCreatedEvent event) {
        totalAppointments++;
    }

    public void onAppointmentCancelled(AppointmentCancelledEvent event) {
        totalCancellations++;
    }

    private String formatDouble(double value) {
        return String.format(Locale.ENGLISH, "%.2f", value);
    }

    public void printSummary() {
        double appointmentRate = totalCalculations > 0 
                ? (double) totalAppointments / totalCalculations * 100 
                : 0.0;
        double cancellationRate = totalAppointments > 0 
                ? (double) totalCancellations / totalAppointments * 100 
                : 0.0;
        long activeAppointments = totalAppointments - totalCancellations;
        double retentionRate = totalAppointments > 0 
                ? (double) activeAppointments / totalAppointments * 100 
                : 0.0;

        StringBuilder sb = new StringBuilder();
        sb.append("\nОБЩАЯ СТАТИСТИКА\n\n")
          .append("Всего расчетов: ").append(totalCalculations).append("\n")
          .append("Всего записей: ").append(totalAppointments).append("\n")
          .append("Всего отмен: ").append(totalCancellations).append("\n")
          .append("Активных записей: ").append(activeAppointments).append("\n")
          .append("Процент записей от расчетов: ").append(formatDouble(appointmentRate)).append("%\n")
          .append("Процент отмен: ").append(formatDouble(cancellationRate)).append("%\n")
          .append("Процент удержания: ").append(formatDouble(retentionRate)).append("%\n");
        System.out.print(sb);
    }
}
