package it.uniroma3.siw.model;
//importazione degli strumenti che serviranno a jakarta per salvare i dati della classe nel database

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Entity
public class Festival {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    //attributi del Festival
    @NotBlank(message = "Il nome è obbligatorio")
    private String name;

    @NotBlank(message = "La città è obbligatoria")
    private String city;

    private String edition;

    @NotNull(message = "La data di inizio è obbligatoria")
    private LocalDate startDate;

    @NotNull(message = "La data di fine è obbligatoria")
    private LocalDate endDate;

    //un festival ha diverse sale dove proiettare i film e in piu cin cascade dici che quando cancelli il festival, cancelli anche le sue sale
    @OneToMany(mappedBy = "festival", cascade = CascadeType.REMOVE  )
    private List<Room> rooms;

    //creo la tabella della relazione molti a molti tra movies e festivals
    @ManyToMany
    @JoinTable(name = "festival_movie",
        joinColumns = @JoinColumn(name = "festival_id"),
            inverseJoinColumns = @JoinColumn(name = "movie_id"))
    private List<Movie> movies; // la lista dei film di questo festival

    //GETTER E SETTER

    //id
    public Long getId(){return id;}
    public void setId(Long id){this.id = id;}

    //name
    public String getName(){return name;}
    public void setName(String name){this.name = name;}

    //city
    public String getCity(){return city;}
    public void setCity(String city){this.city = city;}

    //edition
    public String getEdition(){return edition;}
    public void setEdition(String edition){this.edition = edition;}

    //startDate
    public LocalDate getStartDate(){return startDate;}
    public void setStartDate(LocalDate startDate){this.startDate = startDate;}

    //endDate
    public LocalDate getEndDate(){return endDate;}
    public void setEndDate(LocalDate endDate){this.endDate = endDate;}

    //movies
    public List<Movie> getMovies(){return movies;}
    public void setMovies(List<Movie> movies){this.movies = movies;}

    //rooms
    public List<Room> getRooms(){return rooms;}
    public void setRooms(List<Room> rooms){this.rooms = rooms;}

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Festival festival = (Festival) o;
        return Objects.equals(name, festival.name) && Objects.equals(edition, festival.edition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, edition);
    }


}

