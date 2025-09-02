package com.erhemunerar.service.pesquisa;

import java.io.IOException;
import java.util.List;

import com.erhemunerar.domain.pesquisa.Cargo;
import com.erhemunerar.domain.utils.CSVHelper;
import com.erhemunerar.repository.pesquisa.CargoRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CSVServiceImpl implements CSVService {
  @Autowired
  CargoRepo repository;

  public void save(MultipartFile file) {
    try {
      List<Cargo> cargos = CSVHelper.csvToCargos(file.getInputStream());
      repository.saveAll(cargos);
    } catch (IOException e) {
      throw new RuntimeException("fail to store csv data: " + e.getMessage());
    }
  }

}
