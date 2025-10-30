package ma.ws.jaxrs.repositories;

import ma.ws.jaxrs.entities.Compte;
import ma.ws.jaxrs.entities.TypeCompte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface CompteRepository extends JpaRepository<Compte, Long> {

    // Rechercher des comptes par type
    List<Compte> findByType(TypeCompte type);

    // Rechercher des comptes avec un solde supérieur à une valeur donnée
    List<Compte> findBySoldeGreaterThan(double solde);

    // Rechercher des comptes avec un solde inférieur à une valeur donnée
    List<Compte> findBySoldeLessThan(double solde);

    // Rechercher des comptes avec un solde entre deux valeurs
    List<Compte> findBySoldeBetween(double soldeMin, double soldeMax);

    // Rechercher des comptes créés après une date donnée
    List<Compte> findByDateCreationAfter(Date date);

    // Rechercher des comptes créés avant une date donnée
    List<Compte> findByDateCreationBefore(Date date);

    // Rechercher des comptes par type et avec un solde supérieur à une valeur
    List<Compte> findByTypeAndSoldeGreaterThan(TypeCompte type, double solde);

    // Requête personnalisée : compter les comptes par type
    @Query("SELECT COUNT(c) FROM Compte c WHERE c.type = :type")
    long countByType(@Param("type") TypeCompte type);

    // Requête personnalisée : obtenir la somme des soldes par type
    @Query("SELECT SUM(c.solde) FROM Compte c WHERE c.type = :type")
    Double getSommeSoldesByType(@Param("type") TypeCompte type);

    // Requête personnalisée : obtenir les comptes avec les soldes les plus élevés
    @Query("SELECT c FROM Compte c ORDER BY c.solde DESC")
    List<Compte> findAllOrderBySoldeDesc();

    // Requête personnalisée : obtenir les comptes créés dans une période donnée
    @Query("SELECT c FROM Compte c WHERE c.dateCreation BETWEEN :dateDebut AND :dateFin")
    List<Compte> findByDateCreationBetween(@Param("dateDebut") Date dateDebut, @Param("dateFin") Date dateFin);
}
