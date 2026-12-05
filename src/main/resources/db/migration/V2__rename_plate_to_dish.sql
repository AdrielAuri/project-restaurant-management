ALTER TABLE plate RENAME TO dish;

ALTER TABLE dish
    RENAME COLUMN plate_name TO dish_name;
