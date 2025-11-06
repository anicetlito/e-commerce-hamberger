package com.burgeur.DtoServiceId;

import java.time.LocalDate;
import java.time.LocalTime;

public record CommandeDtoId(
		LocalDate dateCom, 
		LocalTime heurCom, 
		String lieuCom,
		int qteCom,
		String validCom,
		int idItem
){}
