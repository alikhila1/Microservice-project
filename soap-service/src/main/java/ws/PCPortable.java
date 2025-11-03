package ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/**
 * Modèle représentant un PC portable.
 */
@XmlRootElement(name="PCPortable")
@XmlAccessorType(XmlAccessType.FIELD)
class PCPortable {

    private String _id;
    private String reference;
    private String title;
    private String description;
    private String link;
    private String price;
    private String marque;

    public PCPortable(String _id, String reference, String title, String description, String link, String price, String marque) {
        this._id = _id;
        this.reference = reference;
        this.title = title;
        this.description = description;
        this.link = link;
        this.price = price;
        this.marque = marque;
    }

    public PCPortable() {
    }

    // Getters et Setters
    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }
}
