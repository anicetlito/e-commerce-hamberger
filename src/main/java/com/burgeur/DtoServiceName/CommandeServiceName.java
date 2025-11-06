package com.burgeur.DtoServiceName;

import java.time.LocalDate;
import java.time.LocalTime;

public record CommandeServiceName(
		LocalDate dateCom, 
		LocalTime heurCom, 
		String lieuCom,
		int qteCom,
		int totalCom,
		String validCom,
		String NameIdItem,
		String NameIdUser
){
}
