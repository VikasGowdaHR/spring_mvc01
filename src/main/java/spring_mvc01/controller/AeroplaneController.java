package spring_mvc01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import spring_mvc01.dao.PilotDao;
import spring_mvc01.dto.PilotDto;

@Controller
public class AeroplaneController {
	@Autowired
	ModelAndView mav;
	@Autowired
	PilotDao dao;

	@RequestMapping("/insert")
	@ResponseBody
	public String insertData(@ModelAttribute PilotDto pdto) {
		String msg = dao.insert(pdto);
		return msg;
	}

	@RequestMapping("/fid")
	public ModelAndView fetchById(@ModelAttribute PilotDto pdto) {
		System.out.println(pdto.getEmail());
		Object obj = dao.fetchById(pdto.getEmail());
		mav.addObject("msg", obj);
		mav.setViewName("dummy.jsp");
		return mav;
	}

	@RequestMapping("/fall")
	public ModelAndView fetchAll() {
		Object obj = dao.fetchAll();
		mav.addObject("msg", obj);
		mav.setViewName("display.jsp");
		return mav;
	}

	@RequestMapping("/did")
	public ModelAndView deleteById(@ModelAttribute PilotDto pdto) {
		String msg = dao.deleteByID(pdto.getEmail());
		mav.addObject("msg", msg);
		mav.setViewName("dummy.jsp");
		return mav;
	}

	@RequestMapping("/dall")
	public ModelAndView deleteAll() {
		String msg = dao.deleteAll();
		mav.addObject("msg", msg);
		mav.setViewName("dummy.jsp");
		return mav;
	}

	@RequestMapping("/login")
	public ModelAndView login(@ModelAttribute PilotDto pdto) {
		Object result = dao.loginValidation(pdto.getEmail(), pdto.getPassword());
		if (result instanceof PilotDto) {
			mav.addObject("msg", "Login Successful! Welcome " + pdto.getEmail());
			mav.setViewName("welcome.jsp");
		} else {
			mav.addObject("msg", "Invalid Credentials! Try Again.");
			mav.setViewName("login.jsp");
		}
		return mav;
	}

}
