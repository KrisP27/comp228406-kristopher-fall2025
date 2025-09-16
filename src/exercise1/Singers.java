package exercise1;

public class Singers {
    private int id;
    private String name;
    private String address;
    private String date_of_birth;
    private int albums;

    public Singers() {
        this.id = 0;
        this.name = "";
        this.address = "";
        this.date_of_birth = "";
        this.albums = 0;
    }

    public Singers(Integer id, String name, String address, String date_of_birth, Integer albums) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.date_of_birth = date_of_birth;
        this.albums = albums;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setDate_of_birth(String date_of_birth) {
        this.date_of_birth = date_of_birth;
    }

    public void setAlbums(int albums) {
        this.albums = albums;
    }

    public void setAll(int id, String name, String address, String date_of_birth, int albums) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.date_of_birth = date_of_birth;
        this.albums = albums;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getDate_of_birth() {
        return date_of_birth;
    }

    public int getAlbums() {
        return albums;
    }
}