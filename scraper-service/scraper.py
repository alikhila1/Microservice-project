from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.chrome.service import Service
from webdriver_manager.chrome import ChromeDriverManager  # Pour gérer automatiquement le chromedriver
import time

# Configurer Selenium avec un driver (Chrome, Firefox, etc.)
all_products = []
# Ouvrir le site
urls = ["https://www.mega.tn/informatique/ordinateur_portable/pc_portable","https://www.mega.tn/telephonie_internet/tablettes_tactiles/tablettes","https://www.mega.tn/informatique/ordinateur_bureau/pc-de-bureau"]
for url in urls:
    # Utilisation du Service pour spécifier le chemin du chromedriver
    service = Service(ChromeDriverManager().install())
    driver = webdriver.Chrome(service=service)

    driver.get(url)

    # Liste pour stocker les produits

    # Dernière hauteur de page connue
    last_height = driver.execute_script("return document.body.scrollHeight")

    while True:
        # Descendre jusqu'en bas de la page
        driver.execute_script("window.scrollTo(0, document.body.scrollHeight);")

        # Attendre le chargement des nouveaux produits
        time.sleep(2)  # Ajuster selon la vitesse de chargement du site

        # Vérifier la nouvelle hauteur de la page
        new_height = driver.execute_script("return document.body.scrollHeight")

        # Si aucune nouvelle donnée n'est chargée, arrêter la boucle
        if new_height == last_height:
            break

        last_height = new_height

    # Extraire les informations des produits après le chargement complet
    from bs4 import BeautifulSoup
    soup = BeautifulSoup(driver.page_source, "html.parser")

    # Trouver tous les éléments produits
    products = soup.find_all("div", class_="product-item")

    for product in products:
        # Titre du produit
        title_tag = product.find("div", class_="title")
        title = title_tag.text.strip() if title_tag else "Non spécifié"

        # Lien du produit
        link_tag = title_tag.find("a") if title_tag else None
        link = link_tag["href"] if link_tag else "Non spécifié"

        desc_tag = product.find("span", class_="cl_desc")
        desc = desc_tag.text.strip() if desc_tag else "Non spécifié"
        
        ref_tag = product.find("div", class_="brand")
        ref = ref_tag.text.strip() if ref_tag else "Non spécifié"
        
        marq_tag = product.find("b", class_="cl_mark")
        marq = marq_tag.text.strip() if marq_tag else "Non spécifié"
        
        # Prix du produit
        price_tag = product.find("span" ,  class_="value")
        if not price_tag :
            price_tag = product.find("div" ,  class_="price-current2 pull-right")
            
        price = price_tag.text.strip() 
        if " DT" in price:
            price = price.replace(" DT","")
        # Ajouter les informations à la liste
        x=url.split("/")
        all_products.append({
            "type":x[len(x)-1],
            "reference" : ref,
            "title": title,
            "description" : desc,
            "link": link,
            "price": price,
            "marque" : marq
            
        })

        # Afficher les produits capturés
        print(f"Produit : {title}")
        print(f"Lien : {link}")
        print(f"Prix : {price}")
        print("-" * 50)

    # Fermer le navigateur
    driver.quit()

    # Nombre total de produits récupérés
print(f"Nombre total de produits récupérés : {len(all_products)}")

from pymongo import MongoClient

# MongoDB connection details
mongo_uri = "mongodb://localhost:27017"  # Replace with your MongoDB URI
database_name = "product_database"

try:
    # Connect to MongoDB
    client = MongoClient(mongo_uri)
    client.drop_database(database_name)

    db = client[database_name]  # Access the database
    for product in all_products:
        collection_name = product["type"]
        collection = db[collection_name]  # Access the collection

        # Insert the list of products
        if all_products:
            result = collection.insert_one(product)
            # print(f"Inserted {len(result.inserted_ids)} products into the collection.")
        else:
            print("No products to insert.")

except Exception as e:
    print(f"An error occurred: {e}")
finally:
    client.close()
