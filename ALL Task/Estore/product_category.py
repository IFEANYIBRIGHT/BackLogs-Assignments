from enum import Enum
from Estore.product import Product

class ProductCategory(Product,Enum):
    ELECTRONICS = "ELECTRONICS"
    GROCERIES = "GROCERIES"
    UTENSILS = "UTENSILS"
    CLOTHING = "CLOTHING"