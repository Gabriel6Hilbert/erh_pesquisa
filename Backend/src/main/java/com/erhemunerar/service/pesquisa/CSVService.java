package com.erhemunerar.service.pesquisa;

import org.springframework.web.multipart.MultipartFile;

public interface CSVService {
  
  public void save(MultipartFile file);

}