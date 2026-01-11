package com.elitech.services;

import org.springframework.stereotype.Service;

import com.elitech.model.Calcule;
@Service
public class CalculeImplement implements CalculeInterface {

	@Override
	public int somme(Calcule calcule) {
		// TODO Auto-generated method stub
		return calcule.getA()+calcule.getB();
	}

	@Override
	public int produit(Calcule calcule) {
		// TODO Auto-generated method stub
		return calcule.getA()*calcule.getB();
	}

	@Override
	public double factoriel(int f) {
		// TODO Auto-generated method stub
		double fact=1;
		for (int i=2; i<=f ; i++)
		{
			fact*=i;
		}
		
		
		return fact;
	}

	@Override
	public int pgcd(Calcule calcule) {
		// TODO Auto-generated method stub
		int x=calcule.getA();
		int y=calcule.getB();
		while(x!=y)
		{
			if(x>y)
				x=x-y;
			else
				y=y-x;
		}
		
		return x;
	}

}
