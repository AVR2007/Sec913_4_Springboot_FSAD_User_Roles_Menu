package mth.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import mth.services.RoleMenuService;

@CrossOrigin(origins = "*")
@RestController
public class RoleMenuController {
	@Autowired
	RoleMenuService RMS;

	@GetMapping("/roles")
	public Object getRoles() {
		return RMS.getRoles();
	}

	@PostMapping("/roles")
	public Object addRole(@RequestBody Map<String, Object> data) {
		return RMS.addRole(data);
	}

	@GetMapping("/menus")
	public Object getMenus() {
		return RMS.getMenus();
	}

	@PostMapping("/menus")
	public Object addMenu(@RequestBody Map<String, Object> data) {
		return RMS.addMenu(data);
	}

	@PostMapping("/role-mappings")
	public Object mapRoleMenus(@RequestBody Map<String, Object> data) {
		return RMS.mapRoleMenus(data);
	}
}
