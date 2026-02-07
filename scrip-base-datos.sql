CREATE DATABASE ms_clientes
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;



CREATE TABLE persona (
  id              serial PRIMARY KEY,
  nombre          VARCHAR(120) NOT NULL,
  genero          VARCHAR(20),
  edad            INT ,
  identificacion  VARCHAR(20) NOT NULL UNIQUE,
  direccion       VARCHAR(200),
  telefono        VARCHAR(20)
);


CREATE TABLE public.cliente
(
    id serial NOT NULL,
    persona_id integer,
    contrasena text,
    estado boolean,
    PRIMARY KEY (id),
    CONSTRAINT fk_cliente_personas FOREIGN KEY (persona)
        REFERENCES public.persona (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
        NOT VALID
);

ALTER TABLE IF EXISTS public.cliente
    OWNER to postgres;
