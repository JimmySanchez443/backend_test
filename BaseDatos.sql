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


-- base de datos cuentas

CREATE DATABASE ms_cuentas
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;


CREATE TABLE IF NOT EXISTS cuenta (
    id              SERIAL PRIMARY KEY,
    numero_cuenta   VARCHAR(20)  NOT NULL UNIQUE,
    tipo_cuenta     VARCHAR(20)  NOT NULL,
    saldo_inicial   NUMERIC(14,2) NOT NULL CHECK (saldo_inicial >= 0),
    estado          BOOLEAN NOT NULL,
    cliente_id      BIGINT NOT NULL
);

CREATE TABLE IF NOT EXISTS movimiento (
    id               SERIAL PRIMARY KEY,
    cuenta_id        BIGINT NOT NULL,
    fecha            TIMESTAMP NOT NULL DEFAULT NOW(),
    tipo_movimiento  VARCHAR(20) NOT NULL,
    valor            NUMERIC(14,2) NOT NULL, 
    saldo            NUMERIC(14,2) NOT NULL CHECK (saldo >= 0),

    CONSTRAINT fk_movimiento_cuenta
      FOREIGN KEY (cuenta_id) REFERENCES cuenta(id) ON DELETE RESTRICT

);



