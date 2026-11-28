package com.arakan.carlicense.home;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.arakan.carlicense.owner.OwnerService;

import lombok.RequiredArgsConstructor;


@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class DashboardController {

	// Owner Service
	private final OwnerService ownerSer;
	// ============================
	// CarLicense Dashboard
	// ============================
	@GetMapping("")
	public String dashboard() {
		return "dashboard";
	}
	
	// ===============================
	// User List
	// ===============================
	@GetMapping ("/userlist")
	public String userList(Model model) {
		model.addAttribute("owners",ownerSer.findAllOwner());
		return "userlist";
	}
	
	// ==============================
	// User List
	// ==============================
	@GetMapping("/userview/{id}")
	public String userView(@PathVariable Long id,Model model) {
		model.addAttribute("owner",ownerSer.findById(id));
		return "userView";
	}
}
