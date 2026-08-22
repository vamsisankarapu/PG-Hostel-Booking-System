package com.example.hostelmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.hostelmanagement.entity.SuperAdmin;
import com.example.hostelmanagement.service.HostelService;
import com.example.hostelmanagement.service.RoomService;
import com.example.hostelmanagement.service.SuperAdminService;

import jakarta.servlet.http.HttpSession;

@Controller
public class SuperAdminController {
	@Autowired
	private SuperAdminService superadminService;
	@Autowired
	private HostelService hostelService;
	@Autowired
	private RoomService roomService;
	 

	@PostMapping("/superadminLogin")
	public String adminLogin(@RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {
		System.out.println("Username: " + username);
		System.out.println("Password: " + password);

		SuperAdmin superadmin = superadminService.loginAdmin(username, password);

		System.out.println("Admin found: " + superadmin);

//SuperAdmin superadmin = superadminService.loginAdmin(username, password);
if(superadmin!=null)
{
session.setAttribute("superadmin", superadmin);
session.setAttribute("superadminname", superadmin.getUsername());
session.setAttribute("superadminid", superadmin.getId());
model.addAttribute("totalHostels", hostelService.getHostelCount());
model.addAttribute("totalRooms", roomService.getRoomsCount());
model.addAttribute("availableRooms", roomService.getAvailableRooms().size());

return "Super-Admin-Dashboard";
}
else {
	model.addAttribute("message", "invalid credentials");
	return "SuperAdmin-login";
}

	}

	
	@GetMapping("/new-Admin")
	public String addRoom(@RequestParam("hostelId") Long hostelId, Model model) {
	    model.addAttribute("hostelId", hostelId);
	    return "add-new-admin";
	}
}
