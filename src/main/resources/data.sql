-- Insert data into APP_USER table
INSERT INTO app_user (user_name, password) VALUES ('john_doe', 'password123');
INSERT INTO app_user (user_name, password) VALUES ('alice_smith', 'alice@123');
INSERT INTO app_user (user_name, password) VALUES ('bob_jones', 'bob@789');

INSERT INTO INGREDIENTS (ingredient_name, group_id) VALUES ('parsley', 1);
INSERT INTO INGREDIENTS (ingredient_name, group_id) VALUES ('tomeatoe', 1);



INSERT INTO INGREDIENT_GROUPS (group_name) VALUES ('Vegetable');
INSERT INTO INGREDIENT_GROUPS (group_name) VALUES ('Meat');

INSERT INTO RECIPES (recipe_title, instructions, hyper_link_video, hyper_link_image ) VALUES ('Macarrones a la boloniesa', 'Primero el tomate', '', '');

INSERT INTO RECIPE_INGREDIENTS VALUES (11, 1, 1, 4, 'units' );
INSERT INTO RECIPE_INGREDIENTS VALUES (12, 1, 2, 200, 'gr' );


INSERT INTO CATEGORIES (category_name) VALUES ('Vegan');
INSERT INTO CATEGORIES (category_name) VALUES ('High Carbs');
INSERT INTO CATEGORIES (category_name) VALUES('Meat');
INSERT INTO CATEGORIES (category_name) VALUES('fast');


INSERT INTO RECIPE_CATEGORIES VALUES (1, 1 );
INSERT INTO RECIPE_CATEGORIES VALUES (1, 2 );
INSERT INTO RECIPE_CATEGORIES VALUES (1, 3 );
INSERT INTO RECIPE_CATEGORIES VALUES (1, 4 );

INSERT INTO MEASUREMENTS VALUES ('ml', 'MiliLiter', 'Metric');
INSERT INTO MEASUREMENTS VALUES ('l', 'Liter', 'Metric');
INSERT INTO MEASUREMENTS VALUES ('pt', 'Pint', 'Metric');
INSERT INTO MEASUREMENTS VALUES ('qt', 'Quart', 'Imperial');

INSERT INTO MEASUREMENTS VALUES ('gr', 'gram', 'Metric');
INSERT INTO MEASUREMENTS VALUES ('Kg', 'Kilogram', 'Metric');
INSERT INTO MEASUREMENTS VALUES ('oz', 'Ounze', 'Imperial');
INSERT INTO MEASUREMENTS VALUES ('lb', 'Pound', 'Imperial');

INSERT INTO WEIGHT_CONVERSIONS VALUES ('gr', 1);
INSERT INTO WEIGHT_CONVERSIONS VALUES ('Kg', 1000);
INSERT INTO WEIGHT_CONVERSIONS VALUES ('oz', 28.3495);
INSERT INTO WEIGHT_CONVERSIONS VALUES ('lb', 453.592);

INSERT INTO VOLUME_CONVERSIONS VALUES ('ml', 1);
INSERT INTO VOLUME_CONVERSIONS VALUES ('l', 1000);
INSERT INTO VOLUME_CONVERSIONS VALUES ('pt', 473.176);
INSERT INTO VOLUME_CONVERSIONS VALUES ('qt', 946.353)
