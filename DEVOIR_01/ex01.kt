package DEVOIR_01.ex01
///////////////

open class Personne (var nom: String, var prenom: String,var email:String ){
    open fun afficherInfos(){
        println("nom:$nom,prenom:$prenom , email:$email")
    }
}
//////////////////////////////
class Utilisateur(var idUtilisateur:Int , val emprunts: MutableList<Emprunt> = mutableListOf() , nom: String,  prenom: String, email:String):
    Personne(nom,prenom,email){

    fun emprunterLivre(livre: Livre, dateEmprunt: String){
        if (livre.disponiblePourEmprunt()){
            livre.mettreAJourStock(livre.nombreExemplaires-1)
            val emprunt= Emprunt(this,livre,dateEmprunt)
            emprunts.add(emprunt)
        }
    }
    fun afficherEmprunts(){
        for (i in emprunts){
            println(i)
        }
    }
}
//////////////////////////////
class Livre (var titre : String, var auteur : String , var isbn : String, var nombreExemplaires : Int){

    fun disponiblePourEmprunt(): Boolean{
        return nombreExemplaires >= 1
    }

    fun mettreAJourStock( nouveauStock: Int){
        nombreExemplaires = nouveauStock
    }

    fun afficherDetails(){
        println("titre:$titre , auteur:$auteur, isbn:$isbn, nombre exemplaires : $nombreExemplaires")
    }
}
/////////////////////////////////////

class Emprunt(var utilisateur : Utilisateur, var livre : Livre, var dateEmprunt : String, var dateRetour : String?= null){

    fun afficherDetails(){
        println("Utilisateur : ${utilisateur.nom} , livre: ${livre.titre} (en stock : ${livre.nombreExemplaires}) , date emprunt : $dateEmprunt , " +
                "date retour : $dateRetour")
    }

    fun retournerLivre(date: String ){
        dateRetour= date
        livre.mettreAJourStock(livre.nombreExemplaires+1)
    }
}
/////////////////////////////
abstract class GestionBibliotheque(){

    val utilisateurs : MutableList<Utilisateur> = mutableListOf()
    val livres : MutableList<Livre> = mutableListOf()
    abstract fun ajouterUtilisateur(utilisateur: Utilisateur)
    abstract fun ajouterLivre(livre: Livre)
    abstract fun afficherTousLesLivres()
}
///////////////////////////////
class Bibliotheque():GestionBibliotheque(){

    override fun ajouterUtilisateur(utilisateur: Utilisateur) {
        utilisateurs.add(utilisateur)
    }

    override fun afficherTousLesLivres() {
        livres.forEach { ele -> println(ele) }
    }

    override fun ajouterLivre(livre: Livre) {
        livres.add(livre)
    }
}


fun main(){

    var l1= Livre("livre1","oss","edd",200)
    var l2= Livre("livre2","ily","rr",300)
    var l3= Livre("livre3","mar","goumri",500)
    var biblio= Bibliotheque()

    biblio.ajouterLivre(l1)
    biblio.ajouterLivre(l2)
    biblio.ajouterLivre(l3)

    var listes= mutableListOf<Emprunt>()

    var user01= Utilisateur(1,listes,"othmane","eddahane","edd@gmail.com")
    var user02= Utilisateur(2,listes,"faycal","tttttt","fay@gmail.com")
    var user03= Utilisateur(3,listes,"aymane","aaaaaaaaa","eaymane@gmail.com")


    biblio.ajouterUtilisateur(user01)
    biblio.ajouterUtilisateur(user02)
    biblio.ajouterUtilisateur(user03)

    var e1 = Emprunt(user01,l1,"1/10/25")
    var e2 = Emprunt(user02,l2,"1/10/25")
    var e3 = Emprunt(user03,l3,"1/10/25")

    listes.add(e1)
    listes.add(e2)
    listes.add(e3)

    println("------------- etat initial des livres -----------")
    l1.afficherDetails()
    l2.afficherDetails()
    l3.afficherDetails()

    println("--------------- Utilisateurs -----------------")
    user01.afficherInfos()
    user02.afficherInfos()
    user03.afficherInfos()

    println("---------------- Emprunts créés manuellement (stock inchangé) -------------")
    e1.afficherDetails()
    e2.afficherDetails()
    e3.afficherDetails()

    println("---------------- Emprunts via fonction emprunterLivre() ----------------")
    user01.emprunterLivre(l1,"2/10/25")
    user02.emprunterLivre(l2,"2/10/25")
    user03.emprunterLivre(l3,"2/10/25")

    l1.afficherDetails()
    e1.afficherDetails()


    println("_______________________________________________")


    e1.retournerLivre("20/10/25")

    l1.afficherDetails()
    e1.afficherDetails()


}
