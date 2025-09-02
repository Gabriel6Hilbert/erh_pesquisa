package com.erhemunerar.api.v1.model.admin.empresa;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RamoAtividadeListDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private List<RamoAtividadeDTO> ramos = new ArrayList<>();
	
}
