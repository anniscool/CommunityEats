-- NOTE: this data has been generated via an LLM. this data is automaticaly inserted into the H2 database upon running the app

-- Cook
INSERT INTO USERS (email, password, firstName, middleName, lastName, phoneNum, userType, strikes, isBanned, bio, cuisines, rating, street, postcode, state)
VALUES (
           'cook@test.com',
           '$2a$10$99SrWv3p9XnbrLtw2fmhNuShReCRk7dyOK16oVnpjdksCavdDtUAC',              -- note: maps to password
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
           '$2a$10$99SrWv3p9XnbrLtw2fmhNuShReCRk7dyOK16oVnpjdksCavdDtUAC',          -- note: maps to password
           'Jack', NULL, 'Nguyen',
           '0498765432',
           'buyer',
           0, FALSE
       ),
    (
        'sylvia@test.com',
        '$2a$10$99SrWv3p9XnbrLtw2fmhNuShReCRk7dyOK16oVnpjdksCavdDtUAC',          -- note: maps to password
        'Sylvia', NULL, 'Patterson',
        '0420333444',
        'buyer',
        0, FALSE
    );

-- ===== LISTINGS (all belonging to cookID = 1, Maria) =====

-- ===== LISTINGS (all belonging to cookID = 1, Maria) =====
-- ===== LISTINGS (all belonging to cookID = 1, Maria) =====
INSERT INTO listings (name, description, img, cuisineType, dietaryType, ingredients, price, portions, isActive, streetAddress, cityAddress, stateAddress, postcodeAddress, pickupDate, pickupTimes, mealRating, cookID)
    VALUES
        ('Chicken Adobo', 'Classic Filipino braised chicken in soy sauce, vinegar and garlic, served with steamed rice.', '/images/mealListingImages/chickenAdobo.jpg', 'FILIPINO', '["GLUTENFREE"]', '["Chicken thigh", "Soy sauce", "Vinegar", "Garlic", "Bay leaves", "Rice"]', 14.50, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 1, '["12:00:00", "18:00:00"]', 4.8, 1),
        ('Pork Sinigang', 'Sour tamarind soup with pork, vegetables and rice on the side.', '/images/mealListingImages/porkSinigang.jpg', 'FILIPINO', '["GLUTENFREE", "NUTFREE"]', '["Pork ribs", "Tamarind", "Kangkong", "Radish", "Tomato", "Rice"]', 15.00, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 1, '["18:30:00"]', 4.6, 1),
        ('Pancit Bihon', 'Stir-fried rice noodles with vegetables and chicken.', '/images/mealListingImages/pancitBihon.jpg', 'FILIPINO', '["DAIRYFREE"]', '["Rice noodles", "Chicken", "Carrot", "Cabbage", "Soy sauce"]', 13.00, 3, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 2, '["12:00:00", "13:00:00", "17:30:00"]', 4.3, 1),
        ('Lumpia Shanghai', 'Crispy Filipino spring rolls filled with seasoned pork and vegetables, 10 pieces.', '/images/mealListingImages/lumpiaShanghai.jpg', 'FILIPINO', '["DAIRYFREE"]', '["Pork mince", "Carrot", "Spring onion", "Spring roll wrapper"]', 10.00, 4, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 2, '["17:00:00"]', 4.9, 1),
        ('Beef Kare-Kare', 'Oxtail and vegetable stew in rich peanut sauce, served with bagoong.', '/images/mealListingImages/beefKareKare.jpg', 'FILIPINO', '["GLUTENFREE"]', '["Oxtail", "Peanut butter", "Eggplant", "Green beans", "Bok choy"]', 17.50, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 3, '["19:00:00", "19:30:00"]', 4.7, 1),
        ('Sisig', 'Sizzling chopped pork face and liver with onions, chili and calamansi.', '/images/mealListingImages/sisig.jpg', 'FILIPINO', '["GLUTENFREE"]', '["Pork", "Onion", "Chili", "Calamansi", "Mayonnaise"]', 16.00, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 3, '["19:30:00"]', 4.5, 1),
        ('Pad Thai', 'Stir-fried rice noodles with tamarind sauce, tofu, egg, bean sprouts and peanuts.', '/images/mealListingImages/padThai.jpg', 'THAI', '["VEGETARIAN"]', '["Rice noodles", "Tofu", "Egg", "Bean sprouts", "Peanuts", "Tamarind sauce"]', 13.50, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 1, '["12:30:00", "18:30:00"]', 4.4, 1),
        ('Green Curry Chicken', 'Thai green curry with chicken, eggplant and Thai basil, served with jasmine rice.', '/images/mealListingImages/greenCurryChicken.jpg', 'THAI', '["GLUTENFREE"]', '["Chicken", "Green curry paste", "Coconut milk", "Eggplant", "Thai basil", "Rice"]', 15.50, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 2, '["18:00:00"]', 4.6, 1),
        ('Tom Yum Soup', 'Hot and sour Thai soup with prawns, mushrooms and lemongrass.', '/images/mealListingImages/tomYumSoup.jpg', 'THAI', '["DAIRYFREE"]', '["Prawns", "Lemongrass", "Mushroom", "Lime leaves", "Chili", "Fish sauce"]', 12.00, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 2, '["18:30:00"]', 4.2, 1),
        ('Mango Sticky Rice', 'Sweet coconut sticky rice with fresh mango slices.', '/images/mealListingImages/mangoStickyRice.jpg', 'THAI', '["VEGETARIAN"]', '["Glutinous rice", "Coconut milk", "Mango", "Sugar"]', 9.00, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 3, '["12:00:00", "17:00:00"]', 4.9, 1),
        ('Pho Bo', 'Vietnamese beef noodle soup with fresh herbs and bean sprouts.', '/images/mealListingImages/phoBo.jpg', 'VIETNAMESE', '["DAIRYFREE"]', '["Rice noodles", "Beef", "Beef broth", "Bean sprouts", "Basil", "Lime"]', 14.00, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 1, '["19:00:00"]', 4.7, 1),
        ('Banh Mi', 'Vietnamese baguette with grilled pork, pate, pickled vegetables and coriander.', '/images/mealListingImages/banhMi.jpg', 'VIETNAMESE', '["DAIRYFREE"]', '["Baguette", "Pork", "Pate", "Carrot", "Daikon", "Coriander"]', 10.50, 1, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 1, '["12:15:00", "12:45:00"]', 4.8, 1),
        ('Vietnamese Spring Rolls', 'Fresh rice paper rolls with prawn, vermicelli and herbs, served with peanut dipping sauce.', '/images/mealListingImages/vietnameseSpringRolls.jpg', 'VIETNAMESE', '["GLUTENFREE"]', '["Rice paper", "Prawn", "Vermicelli noodles", "Lettuce", "Mint", "Peanut sauce"]', 11.00, 3, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 2, '["17:30:00"]', 4.5, 1),
        ('Bun Cha', 'Grilled pork patties with rice vermicelli, herbs and dipping sauce.', '/images/mealListingImages/bunCha.jpg', 'VIETNAMESE', '["DAIRYFREE"]', '["Pork mince", "Rice vermicelli", "Lettuce", "Herbs", "Fish sauce"]', 14.50, 2, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 3, '["18:00:00", "18:30:00"]', 4.3, 1),
        ('Vietnamese Iced Coffee Flan', 'Silky egg custard flan topped with condensed milk and coffee.', '/images/mealListingImages/vietnameseIcedCoffeeFlan.jpg', 'VIETNAMESE', '["VEGETARIAN"]', '["Eggs", "Condensed milk", "Coffee", "Sugar"]', 8.00, 4, TRUE, '22 Rosewood Street', 'Preston', 'VIC', 3072, CURRENT_DATE() + 3, '["13:00:00"]', 4.9, 1);

-- ===== ORDERS (all placed by buyerID = 2, Jack) =====
INSERT INTO Orders (orderStatus,pickupDate,pickupTime,total,buyerID)
    VALUES
        ('ACCEPTED', CURRENT_DATE + 1, '18:00:00', 29.00, 2),
        ('UNCONFIRMED', CURRENT_DATE + 2, '17:00:00', 10.00, 2),
        ('ACCEPTED', CURRENT_DATE + 1, '18:30:00', 40.50, 2),
        ('REJECTED', CURRENT_DATE + 1, '19:00:00', 14.00, 2),
        ('UNCONFIRMED', CURRENT_DATE + 3, '13:00:00', 22.00, 2);

INSERT INTO OrderItems ( orderID, listingID, itemName, quantity, unitPrice, prepared)
    VALUES
        (1, 1, 'Meal 1', 2, 14.50, FALSE),
        (2, 4, 'Meal 4', 1, 10.00, FALSE),
        (3, 7, 'Meal 7', 3, 13.50, FALSE),
        (4, 11, 'Meal 11', 1, 14.00, FALSE),
        (5, 13, 'Meal 13', 2, 11.00, FALSE);

