package entity;

import java.util.Objects;

public class Employe implements Comparable<Employe> {
    private int id;
    private String nom;
    private String prenom;
    private String nomDepartement;
    private int grade;
    public Employe() {}
    public Employe(int id,String nom, String prenom, String nomDepartement, int grade) {
      this.id = id;
        this.nom = nom;
        this.prenom = prenom;
         this.nomDepartement = nomDepartement;
         this.grade = grade;
    }
    public Employe(int id,String nom) {
        this.id = id;
        this.nom = nom;

    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;

    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNomDepartement() {
        return nomDepartement;
    }

    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (obj instanceof Employe employe) {
            return employe.id == this.id&&employe.nom.equals(this.nom);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nom);
    }

    @Override
    public String toString() {
        return "Employe{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", nomDepartement='" + nomDepartement + '\'' +
                ", grade=" + grade +
                '}';
    }

    @Override
    public int compareTo(Employe o) {
        return id-o.id;
    }
}
