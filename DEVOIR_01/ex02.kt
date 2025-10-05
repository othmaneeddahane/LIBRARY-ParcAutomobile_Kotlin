package DEVOIR_01
//////////////////////////////
abstract class Vehicule( var immatriculation : String, var marque : String, var modele : String, var kilometrage : Int, var disponible : Boolean=true){

    open fun afficherDetails(){
        println("immatriculation: $immatriculation, marque: $marque, modele: $modele , kilometrage: $kilometrage KM")
    }

    fun estDisponible(): Boolean {
        return disponible
    }

    fun marquerIndisponible() {
        disponible = false
    }

    fun marquerDisponible() {
        disponible = true
    }
    fun mettreAJourKilometrage(km: Int){
        kilometrage = km
    }
}
//////////////////////////////////////

class Voiture(var nombrePortes : Int , var typeCarburant : String , immatriculation : String,  marque : String,  modele : String,
              kilometrage : Int,  disponible : Boolean=true ):
    Vehicule(immatriculation,marque,modele, kilometrage ,disponible){

    override fun afficherDetails() {
        super.afficherDetails()
        println("nomre de portes : $nombrePortes , type du carburant : $typeCarburant")
    }
}
////////////////////////

class Moto(var cylindree : Int , immatriculation : String,  marque : String,  modele : String,  kilometrage : Int,  disponible : Boolean=true ):
    Vehicule(immatriculation,marque,modele, kilometrage ,disponible){

    override fun afficherDetails() {
        super.afficherDetails()
        println("cylindre : $cylindree cm3 ")
    }
}
////////////////////////////////////////

class Conducteur(var nom : String , var prenom : String, var numeroPermis : String){

    fun afficherDetails(){
        println("Nom: $nom , Prenom: $prenom , numero du permis:$numeroPermis ")

    }
}
/////////////////////////////////////////

class Reservation(var vehicule : Vehicule , var conducteur : Conducteur , var dateDebut : String , var dateFin : String ,
                  var kilometrageDebut : Int, var kilometrageFin : Int?=null){

    fun cloturerReservation(kilometrageRetour: Int){
        kilometrageFin = kilometrageRetour
        vehicule.mettreAJourKilometrage(kilometrageRetour)
        vehicule.marquerDisponible()
    }

    fun afficherDetails(){
        println("Vehicule: $vehicule , Conducteur: $conducteur , Date de debut: $dateDebut , Date fin: $dateFin " +
                ",kilometrage de Debut: $kilometrageDebut , kilometrage de fin: $kilometrageFin ")
    }
}

class ParcAutomobile(var vehicules : MutableList<Vehicule> , var reservations : MutableList<Reservation>){

    fun ajouterVehicule(vehicule: Vehicule){                                                                                       
        vehicules.add(vehicule)
    }

    fun supprimerVehicule(immatriculation: String){
        vehicules.removeIf{it.immatriculation==immatriculation}
    }

    fun reserverVehicule(immatriculation: String, conducteur: Conducteur,dateDebut: String, dateFin: String){
        val vehicule = vehicules.find { it.immatriculation==immatriculation }
        if (vehicule== null){
            println("Véhicule $immatriculation introuvable.")
            return
        }
        if(!vehicule.estDisponible()){
            println("Véhicule $immatriculation est indisponible")
            return
        }
        val reservation= Reservation(vehicule, conducteur, dateDebut, dateFin ,vehicule.kilometrage )
        reservations.add(reservation)
        vehicule.marquerIndisponible()

    }

    fun afficherVehiculesDisponibles(){
        println("les vehicules dispo est : ")
        val dispo = vehicules.filter { it.estDisponible() }
        dispo.forEach{it.afficherDetails()}
    }

    fun afficherReservations(conducteur: Conducteur ? = null){

        val liste: List<Reservation>

        if (conducteur== null){
             liste = reservations
        }else{
             liste = reservations.filter { it.conducteur == conducteur }
        }
        
        if (liste.isEmpty()){
            println("Aucune réservation en cours.")
        }else{
            liste.forEach {
                println("vehicule:${it.vehicule.immatriculation}, Conducteur:${it.conducteur.nom} ${it.conducteur.prenom} , Du: ${it.dateDebut} Au: ${it.dateFin}" +
                        " , Kilometrage debut: ${it.kilometrageDebut}, Kilometrage fin: ${it.kilometrageFin ?: "Non retourne"}")
            }
        }
    }
}
///////////////////
class VehiculeIndisponibleException(message : String ): Exception(message)
class VehiculeNonTrouveException(message: String): Exception(message)


fun main() {

    val voiture01 = Voiture(4, "gazol", "20000/B/1", "BMW", "320d", 100000)
    val voiture02 = Voiture(4, "gazol", "39856/A/6", "ford", "raptor", 210000)
    val moto01 = Moto(350, "39222/H/26", "YAMAHA", "T-max", 3000)
    val moto02 = Moto(1000, "55667/C/23", "Suzuki", "GSX-R", 5000)

    val parc = ParcAutomobile(mutableListOf(voiture01, voiture02, moto01, moto02), mutableListOf())

    val client01 = Conducteur("othmane", "eddahane", "EC74190")
    val client02 = Conducteur("Sara", "Bennani", "AB56230")
    val client03 = Conducteur("Youssef", "El Amrani", "CD98214")
    
    println("_____________________________________________________________")
    try {
         parc.reserverVehicule("20000/B/1", client01, "04/10/2025", "14/10/2025")
         parc.reserverVehicule("39856/A/6", client02, "10/10/2025", "20/10/2025")
         parc.reserverVehicule("39222/H/26", client03, "05/10/2025", "08/10/2025")
    } catch (e: VehiculeIndisponibleException) {
         println("Erreur : ${e.message}")
    } catch (e: VehiculeNonTrouveException) {
         println("Erreur : ${e.message}")
    }
    
        println("_____________________________________________________________")
        parc.afficherVehiculesDisponibles()
        println("_____________________________________________________________")
        println("Toutes les réservations :")
        parc.afficherReservations()
        println("_____________________________________________________________")
        println("Réservations du client01 :")
        parc.afficherReservations(client01)







    

}