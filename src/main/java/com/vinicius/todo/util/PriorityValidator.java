package com.vinicius.todo.util;

import java.util.Scanner;

public class PriorityValidator {
    
    public static String validatePriority(Scanner sc) {
        String prioridade;
        do {
            System.out.print("Prioridade (ALTA/MEDIA/BAIXA): ");
            prioridade = sc.nextLine().trim().toUpperCase();
            
            if ("ALTA".equals(prioridade) || 
                "MEDIA".equals(prioridade) || 
                "BAIXA".equals(prioridade)) {
                return prioridade;
            }
            
            System.out.println("❌ Prioridade inválida! Digite ALTA, MEDIA ou BAIXA.");
        } while (true);
    }
}