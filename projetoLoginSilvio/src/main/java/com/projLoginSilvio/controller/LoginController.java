package com.projLoginSilvio.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projLoginSilvio.entity.LoginEntity;
import com.projLoginSilvio.service.LoginService;

@RestController
@RequestMapping("/users")
public class LoginController {

	private final LoginService loginService;

	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}

//	query method
	@PostMapping("/auth")
	public ResponseEntity<LoginEntity> authenticate(@RequestBody LoginEntity loginDetails) {
		LoginEntity authenticatedUser = loginService.authenticate(loginDetails.getUsername(),
				loginDetails.getPassword());
			if (authenticatedUser != null) {
					authenticatedUser.setPassword(null);
					return ResponseEntity.ok(authenticatedUser);
				}
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}

	@GetMapping("/{id}")
	public ResponseEntity<LoginEntity> getLoginById(@PathVariable Long id) {
		LoginEntity login = loginService.getLoginById(id);
		if (login != null) {
			return ResponseEntity.ok(login);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<LoginEntity>> getAllLogin() {
		List<LoginEntity> login = loginService.getAllLogin();
		return ResponseEntity.ok(login);
	}

	@PostMapping("/")
	public ResponseEntity<LoginEntity> saveLogin(@RequestBody LoginEntity login) {
		LoginEntity saveLogin = loginService.saveLogin(login);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveLogin);
	}

	@PutMapping("/{id}")
	public ResponseEntity<LoginEntity> updateLogin(@PathVariable Long id, @RequestBody LoginEntity login) {
		LoginEntity updateLogin = loginService.updateLogin(id, login);
		if (updateLogin != null) {
			return ResponseEntity.ok(updateLogin);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}
