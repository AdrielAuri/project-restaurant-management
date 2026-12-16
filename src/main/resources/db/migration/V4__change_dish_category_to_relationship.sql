ALTER TABLE dish
DROP COLUMN category;

ALTER TABLE dish
    ADD COLUMN category_id BIGINT NOT NULL;

ALTER TABLE dish
    ADD CONSTRAINT fk_dish_category
        FOREIGN KEY (category_id)
            REFERENCES category(id);