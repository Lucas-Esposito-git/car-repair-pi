package com.mycompany.car.repair.pi.util;

import javax.swing.*;

public final class AlertUtils {
    private AlertUtils() {}
    public static void info(String message) { JOptionPane.showMessageDialog(null, message, "Car Repair", JOptionPane.INFORMATION_MESSAGE); }
    public static void error(String message) { JOptionPane.showMessageDialog(null, message, "Erro", JOptionPane.ERROR_MESSAGE); }
    public static boolean confirm(String message) { return JOptionPane.showConfirmDialog(null, message, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION; }
}
