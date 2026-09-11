-- NOTE: this data has been generated via an LLM. this data is automaticaly inserted into the H2 database upon running the app

-- Cook
INSERT INTO USERS (email, password, firstName, middleName, lastName, phoneNum, userType, strikes, isBanned, bio, cuisines, rating, street, postcode, state)
VALUES (
           'cook@test.com',
           'password',
           'Maria', NULL, 'Santos',
           '0412345678',
           'cook',
           0, FALSE,
           'Home cook specialising in Filipino and Southeast Asian comfort food. Cooking for 10+ years, love sharing family recipes.',
           '["Filipino", "Thai", "Vietnamese"]',
           4.7,
           '22 Rosewood Street',
           3072,
           'VIC'
       );

-- Buyer
INSERT INTO USERS (email, password, firstName, middleName, lastName, phoneNum, userType, strikes, isBanned)
VALUES (
           'buyer@test.com',
           'password',
           'Jack', NULL, 'Nguyen',
           '0498765432',
           'buyer',
           0, FALSE
       );

-- ===== LISTINGS (all belonging to cookID = 1, Maria) =====

-- ===== LISTINGS (all belonging to cookID = 1, Maria) =====
INSERT INTO listings (name, description, img, cuisineType, dietaryType, ingredients, price, portions, isActive, address, pickupDate, pickupTimes, cookID)
    VALUES
        ('Chicken Adobo', 'Classic Filipino braised chicken in soy sauce, vinegar and garlic, served with steamed rice.', NULL, 'FILIPINO', 'GLUTENFREE', '["Chicken thigh", "Soy sauce", "Vinegar", "Garlic", "Bay leaves", "Rice"]', 14.50, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 1, '["12:00:00", "18:00:00"]', 1),
        ('Pork Sinigang', 'Sour tamarind soup with pork, vegetables and rice on the side.', NULL, 'FILIPINO', 'GLUTENFREE', '["Pork ribs", "Tamarind", "Kangkong", "Radish", "Tomato", "Rice"]', 15.00, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 1, '["18:30:00"]', 1),
        ('Pancit Bihon', 'Stir-fried rice noodles with vegetables and chicken.', NULL, 'FILIPINO', 'DAIRYFREE', '["Rice noodles", "Chicken", "Carrot", "Cabbage", "Soy sauce"]', 13.00, 3, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 2, '["12:00:00", "13:00:00", "17:30:00"]', 1),
        ('Lumpia Shanghai', 'Crispy Filipino spring rolls filled with seasoned pork and vegetables, 10 pieces.', NULL, 'FILIPINO', 'DAIRYFREE', '["Pork mince", "Carrot", "Spring onion", "Spring roll wrapper"]', 10.00, 4, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 2, '["17:00:00"]', 1),
        ('Beef Kare-Kare', 'Oxtail and vegetable stew in rich peanut sauce, served with bagoong.', NULL, 'FILIPINO', 'GLUTENFREE', '["Oxtail", "Peanut butter", "Eggplant", "Green beans", "Bok choy"]', 17.50, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 3, '["19:00:00", "19:30:00"]', 1),
        ('Sisig', 'Sizzling chopped pork face and liver with onions, chili and calamansi.', NULL, 'FILIPINO', 'GLUTENFREE', '["Pork", "Onion", "Chili", "Calamansi", "Mayonnaise"]', 16.00, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 3, '["19:30:00"]', 1),
        ('Pad Thai', 'Stir-fried rice noodles with tamarind sauce, tofu, egg, bean sprouts and peanuts.', NULL, 'THAI', 'VEGETARIAN', '["Rice noodles", "Tofu", "Egg", "Bean sprouts", "Peanuts", "Tamarind sauce"]', 13.50, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 1, '["12:30:00", "18:30:00"]', 1),
        ('Green Curry Chicken', 'Thai green curry with chicken, eggplant and Thai basil, served with jasmine rice.', NULL, 'THAI', 'GLUTENFREE', '["Chicken", "Green curry paste", "Coconut milk", "Eggplant", "Thai basil", "Rice"]', 15.50, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 2, '["18:00:00"]', 1),
        ('Tom Yum Soup', 'Hot and sour Thai soup with prawns, mushrooms and lemongrass.', NULL, 'THAI', 'DAIRYFREE', '["Prawns", "Lemongrass", "Mushroom", "Lime leaves", "Chili", "Fish sauce"]', 12.00, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 2, '["18:30:00"]', 1),
        ('Mango Sticky Rice', 'Sweet coconut sticky rice with fresh mango slices.', NULL, 'THAI', 'VEGETARIAN', '["Glutinous rice", "Coconut milk", "Mango", "Sugar"]', 9.00, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 3, '["12:00:00", "17:00:00"]', 1),
        ('Pho Bo', 'Vietnamese beef noodle soup with fresh herbs and bean sprouts.', NULL, 'VIETNAMESE', 'DAIRYFREE', '["Rice noodles", "Beef", "Beef broth", "Bean sprouts", "Basil", "Lime"]', 14.00, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 1, '["19:00:00"]', 1),
        ('Banh Mi', 'Vietnamese baguette with grilled pork, pate, pickled vegetables and coriander.', NULL, 'VIETNAMESE', 'DAIRYFREE', '["Baguette", "Pork", "Pate", "Carrot", "Daikon", "Coriander"]', 10.50, 1, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 1, '["12:15:00", "12:45:00"]', 1),
        ('Vietnamese Spring Rolls', 'Fresh rice paper rolls with prawn, vermicelli and herbs, served with peanut dipping sauce.', NULL, 'VIETNAMESE', 'GLUTENFREE', '["Rice paper", "Prawn", "Vermicelli noodles", "Lettuce", "Mint", "Peanut sauce"]', 11.00, 3, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 2, '["17:30:00"]', 1),
        ('Bun Cha', 'Grilled pork patties with rice vermicelli, herbs and dipping sauce.', NULL, 'VIETNAMESE', 'DAIRYFREE', '["Pork mince", "Rice vermicelli", "Lettuce", "Herbs", "Fish sauce"]', 14.50, 2, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 3, '["18:00:00", "18:30:00"]', 1),
        ('Vietnamese Iced Coffee Flan', 'Silky egg custard flan topped with condensed milk and coffee.', NULL, 'VIETNAMESE', 'VEGETARIAN', '["Eggs", "Condensed milk", "Coffee", "Sugar"]', 8.00, 4, TRUE, '22 Rosewood Street, Preston VIC', CURRENT_DATE() + 3, '["13:00:00"]', 1);

-- ===== ORDERS (all placed by buyerID = 2, Jack) =====

INSERT INTO ORDERS (orderStatus, quantity, pickupDate, pickupTime, mealID, buyerID)
    VALUES
        ('accepted', 2, CURRENT_DATE() + 1, '18:00:00', 1, 2),
        ('unconfirmed', 1, CURRENT_DATE() + 2, '17:00:00', 4, 2),
        ('accepted', 3, CURRENT_DATE() + 1, '18:30:00', 7, 2),
        ('rejected', 1, CURRENT_DATE() + 1, '19:00:00', 11, 2),
        ('unconfirmed', 2, CURRENT_DATE() + 3, '13:00:00', 13, 2);