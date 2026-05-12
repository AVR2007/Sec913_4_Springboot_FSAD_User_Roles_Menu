package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mth.models.Menus;
import mth.models.Roles;
import mth.models.Rolesmapping;
import mth.repository.MenusRepository;
import mth.repository.RolesRepository;
import mth.repository.RolesmappingRepository;

@Service
public class RoleMenuService {
	@Autowired
	RolesRepository RR;

	@Autowired
	MenusRepository MR;

	@Autowired
	RolesmappingRepository RMR;

	public Object getRoles() {
		return RR.findAll();
	}

	public Object addRole(Map<String, Object> data) {
		Map<String, Object> response = new HashMap<>();
		try {
			String rolename = data.get("rolename").toString().trim();
			if(rolename.isEmpty()) {
				response.put("code", 400);
				response.put("message", "Role name is required");
				return response;
			}

			Roles role = new Roles();
			role.setRole(RR.getMaxRole() + 1);
			role.setRolename(rolename);
			RR.save(role);

			response.put("code", 200);
			response.put("message", "Role added successfully");
			response.put("role", role);
		}catch(Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	public Object getMenus() {
		return MR.findAll();
	}

	public Object addMenu(Map<String, Object> data) {
		Map<String, Object> response = new HashMap<>();
		try {
			String menuname = data.get("menuname").toString().trim();
			if(menuname.isEmpty()) {
				response.put("code", 400);
				response.put("message", "Menu name is required");
				return response;
			}

			Menus menu = new Menus();
			menu.setMid(MR.getMaxMid() + 1);
			menu.setMenu(menuname);
			menu.setIcon("dashboard.png");
			MR.save(menu);

			response.put("code", 200);
			response.put("message", "Menu added successfully");
			response.put("menu", menu);
		}catch(Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}

	@Transactional
	public Object mapRoleMenus(Map<String, Object> data) {
		Map<String, Object> response = new HashMap<>();
		try {
			Long role = Long.valueOf(data.get("role").toString());
			List<?> menuIds = (List<?>) data.get("menuIds");

			if(menuIds == null || menuIds.isEmpty()) {
				response.put("code", 400);
				response.put("message", "Select at least one menu");
				return response;
			}

			RMR.deleteByRole(role);
			for(Object menuId : menuIds) {
				Rolesmapping mapping = new Rolesmapping();
				mapping.setRole(role);
				mapping.setMid(Long.valueOf(menuId.toString()));
				RMR.save(mapping);
			}

			response.put("code", 200);
			response.put("message", "Role menu mapping saved successfully");
			response.put("mappings", RMR.findByRole(role));
		}catch(Exception e) {
			response.put("code", 500);
			response.put("message", e.getMessage());
		}
		return response;
	}
}
