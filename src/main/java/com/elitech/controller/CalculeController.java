package com.elitech.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.elitech.model.Calcule;
import com.elitech.services.CalculeImplement;
import com.elitech.services.CalculeInterface;

@RestController
@RequestMapping("calcule")
public class CalculeController {
	//@Autowired
	public final CalculeImplement calculeInterface;
	
	
	public CalculeController(CalculeImplement calculeInterface) {
		super();
		this.calculeInterface = calculeInterface; // quasi 0
	}

	@PostMapping("somme")
	public String getSomme(@RequestBody Calcule calcule)
	{
		int somme=calculeInterface.somme(calcule);
		return "la somme de"+calcule.getA()+" et "+calcule.getB()+" est "+somme;
		
	}
	@PostMapping("produit")
	public String getProduit(@RequestBody Calcule calcule)
	{
		int produit=calculeInterface.produit(calcule);
		return "le produit de"+calcule.getA()+" et "+calcule.getB()+" est "+produit;
		
	}
	@GetMapping("fact")
	public String getFactoriel(@RequestParam int f)
	{
		double fact=calculeInterface.factoriel(f);
		return "la factoriel de "+f+" est "+fact;
		
	}
	@PostMapping("pgcd")
	public String getPgcd(@RequestBody Calcule calcule)
	{
		int pgcd=calculeInterface.pgcd(calcule);
		return "le pgcd est "+pgcd;
		
	}
}
