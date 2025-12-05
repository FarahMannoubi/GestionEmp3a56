package services;

import entity.Departement;
import entity.Employe;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class AffectationHashMap {
    private Map<Employe, Departement> affectations;
    public AffectationHashMap() {
        affectations = new HashMap<Employe, Departement>();
    }
    public void ajouterEmployeDepartement(Employe e, Departement d){
        affectations.put(e, d);
    }
    public void afficherEmployesEtDepartements(){
       for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
           System.out.println(entry.getKey()+"affecter à"+entry.getValue());
       }
    }
    public void supprimerEmploye (Employe e){
        affectations.remove(e);
    }
public void  supprimerEmployeEtDepartement (Employe e, Departement d){
        affectations.remove(e, d);
    }


    public void afficherEmployes(){
      Set<Employe> employes= affectations.keySet();
      System.out.println(employes);
    }
    public void afficherDepartements(){
        System.out.println(affectations.values());
    }
    public boolean rechercherEmploye (Employe e){
        return affectations.containsKey(e);
    }
    public  boolean rechercherDepartement (Departement d){
        return affectations.containsValue(d);
    }
    public TreeMap<Employe, Departement> trierMap(){
        TreeMap<Employe,Departement> map = new TreeMap<>(affectations);
        return map;
    }
}
