import csv
from faker import Faker

fake = Faker('es_ES')

csv_file = open('llibres.csv', 'w', newline='', encoding='utf-8')
writer = csv.writer(csv_file, delimiter=';')
writer.writerow(['id', 'isbn', 'titol'])

for id in range(10):
    isbn = fake.isbn13()
    titol = fake.sentence(nb_words=4)
    writer.writerow([id, isbn, titol])
