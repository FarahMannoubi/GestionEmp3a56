package services;

import entity.Employe;
import entity.TrierEmployeParGrade;
import entity.TrierEmployeParNomDepartement;
import interfaces.IGestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe> {
    private List<Employe> employes;
    public SocieteArrayList() {
        employes = new ArrayList<>();
    }
    @Override
    public void ajouterEmploye(Employe employe) {
        this.employes.add(employe);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe employe: employes) {
          return  employe.getNom().equals(nom);
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe employe) {
        return employes.contains(employe);
    }

    @Override
    public void supprimerEmploye(Employe employe) {
    employes.remove(employe);
    }

    @Override
    public void afficherEmploye() {
        System.out.println(this.employes);

    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(this.employes);

    }

    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        Comparator<Employe> comparator =new Comparator<Employe>() {

            @Override
            public int compare(Employe o1, Employe o2) {
                return o1.getGrade()-o2.getGrade();
            }
        };
Collections.sort(this.employes,
        new TrierEmployeParNomDepartement().thenComparing(comparator));
    }
}
