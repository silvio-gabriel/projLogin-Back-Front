package com.projLoginSilvio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projLoginSilvio.entity.LoginEntity;
import com.projLoginSilvio.repository.LoginRepository;

@Service
public class LoginService {

	private final LoginRepository loginRepository;

	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}
//	query method
	public LoginEntity authenticate(String username, String password) {
		LoginEntity user = loginRepository.findByUsername(username);
		
			if(user != null && user.getPassword().equals(password)) {
				return user;
			}
			return null;
	}
	
	
	public List<LoginEntity> getAllLogin() {
		return loginRepository.findAll();
	}

	public LoginEntity getLoginById(Long id) {
		Optional<LoginEntity> login = loginRepository.findById(id);
		return login.orElse(null);
	}
	
	public LoginEntity saveLogin(LoginEntity login) {
		return loginRepository.save(login);
	}
	
	public LoginEntity updateLogin(Long id, LoginEntity alterarLog) {
		Optional<LoginEntity> existeLog = loginRepository.findById(id);
			if(existeLog.isPresent()) {
				alterarLog.setId(id);
				return loginRepository.save(alterarLog);
			}
			return null;
	}
	
	public boolean deleteLogin(Long id) {
		Optional<LoginEntity> existeLog = loginRepository.findById(id);
			if(existeLog.isPresent()) {
				loginRepository.deleteById(id);
				return true;
			}
			return false;
	}
}
