package com.erhemunerar.service;

import org.springframework.stereotype.Service;

@Service
public class S3Service {
	
//	@Autowired
//	private AmazonS3 s3client;
//
//	@Value("${s3.bucket}")
//	private String bucketName;
//
//	public URI uploadFile(User user, MultipartFile multipartFile) {
//		try {
//			String fileName = "profileImage-" + user.getUid() + "-" + System.currentTimeMillis();
//			InputStream is = multipartFile.getInputStream();
//			String contentType = multipartFile.getContentType();
//			return uploadFile(is, fileName, contentType);
//		} catch (IOException e) {
//			throw new FileException("Erro de IO: " + e.getMessage());
//		}
//	}
//	
//	public URI uploadFile(MultipartFile multipartFile) {
//		try {
//			String fileName = multipartFile.getOriginalFilename();
//			InputStream is = multipartFile.getInputStream();
//			String contentType = multipartFile.getContentType();
//			return uploadFile(is, fileName, contentType);
//		} catch (IOException e) {
//			throw new FileException("Erro de IO: " + e.getMessage());
//		}
//	}
//
//	public URI uploadFile(InputStream is, String fileName, String contentType) {
//		try {
//			ObjectMetadata meta = new ObjectMetadata();
//			meta.setContentType(contentType);
//			s3client.putObject(bucketName, fileName, is, meta);
//			return s3client.getUrl(bucketName, fileName).toURI();
//		} catch (URISyntaxException e) {
//			throw new FileException("Erro ao converter URL para URI");
//		}
//	}

}
