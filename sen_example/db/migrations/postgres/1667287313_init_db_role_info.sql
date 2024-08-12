-- public.role_menu definition

-- Drop table

-- DROP TABLE public.role_menu;

CREATE TABLE public.role_menu (
	id int8 NOT NULL,
	role_id int8 NOT NULL,
	menu_id int8 NOT NULL,
	created_at int8 NOT NULL,
	created_by int8 NOT NULL,
	updated_at int8 NOT NULL,
	updated_by int8 NOT NULL,
	CONSTRAINT role_menu_pkey PRIMARY KEY (id)
);
CREATE INDEX role_menu_created_by_index ON public.role_menu USING btree (created_by);
CREATE INDEX role_menu_menu_id_index ON public.role_menu USING btree (menu_id);
CREATE INDEX role_menu_role_id_index ON public.role_menu USING btree (role_id);
CREATE INDEX role_menu_updated_by_index ON public.role_menu USING btree (updated_by);