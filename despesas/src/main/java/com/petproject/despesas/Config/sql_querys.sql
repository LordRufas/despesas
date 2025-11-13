--Tabelas e sequencias

create table Utilizadores( id int not null,
username varchar(255) not null,
Password varchar(255) not null,
 PRIMARY KEY (ID));

CREATE SEQUENCE UtilizadoresSeq
START WITH 1
INCREMENT BY 1
NOCACHE;



insert into Utilizadores values(UtilizadoresSeq.NEXTVAL,'admin', 'admin');


create table Ficheiros( id int not null,
utilizador_id int not null,
 ficheiro BLOB NOT NULL,
 data date not null,
 PRIMARY KEY (ID),
 FOREIGN KEY (utilizador_id) REFERENCES utilizadores(id)
);

CREATE SEQUENCE ficheirosSeq
START WITH 1
INCREMENT BY 1
NOCACHE;


create table totais( id int not null,
utilizador_id int not null,
 nome varchar(255),
 valor float not null,
 PRIMARY KEY (ID),
 FOREIGN KEY (utilizador_id) REFERENCES utilizadores(id)
);

CREATE SEQUENCE totaisSeq
START WITH 1
INCREMENT BY 1
NOCACHE;



create table tipo( id int not null,
 nome varchar(255),
 PRIMARY KEY (ID)
);

CREATE SEQUENCE tiposeq
START WITH 1
INCREMENT BY 1
NOCACHE;



create table despesas( id int not null,
utilizador_id int not null,
data date not null,
tipo_id int not null,
 valor float not null,
 PRIMARY KEY (ID),
 FOREIGN KEY (utilizador_id) REFERENCES utilizadores(id),
 FOREIGN KEY (tipo_id) REFERENCES tipo(id)
);

CREATE SEQUENCE despesasSeq
START WITH 1
INCREMENT BY 1
NOCACHE;



create table receitas( id int not null,
utilizador_id int not null,
data date not null,
tipo_id int not null,
 valor float not null,
 PRIMARY KEY (ID),
 FOREIGN KEY (utilizador_id) REFERENCES utilizadores(id),
 FOREIGN KEY (tipo_id) REFERENCES tipo(id)
);

CREATE SEQUENCE receitasSeq
START WITH 1
INCREMENT BY 1
NOCACHE;



create table sessões(id int not null, UTILIZADOR_ID int not null ,PRIMARY KEY (ID),
 FOREIGN KEY (utilizador_id) REFERENCES utilizadores(id)
);

CREATE SEQUENCE sessõesSeq
START WITH 1
INCREMENT BY 1
NOCACHE;


ALTER TABLE sessões
ADD session_id NUMBER;

ALTER TABLE sessões
ADD creation_date date;

ALTER TABLE sessões
drop column SESSION_ID ;

ALTER TABLE sessões
ADD session_id VARCHAR2(40 CHAR);



-- Autenticação


create or replace PROCEDURE doLogin (
    in_username IN  VARCHAR2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2,
    out_password        OUT VARCHAR2,
    out_id OUT NUMBER
)
AS
BEGIN
    SELECT password
    INTO   out_password
    FROM   utilizadores
    WHERE  username = in_username;

    SELECT id
    INTO   out_id
    FROM   utilizadores
    WHERE  username = in_username;

    statusCode := 200;
    statusMessage := 'Sucess';

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        out_password := NULL;
        out_id := -1;
        statusCode := 200;
        statusMessage := 'No user found';
    WHEN OTHERS THEN
        out_password := NULL;
        statusCode := 500;
        out_id := -1;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;




CREATE OR REPLACE PROCEDURE saveSession (
    in_sessionid IN  NUMBER,
    in_username IN  VARCHAR2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS

user_id number;
BEGIN

    user_id := -1;

    SELECT id
    INTO   user_id
    FROM   utilizadores
    WHERE  username = in_username;

    IF user_id = -1 then

        statusCode := 200;
        statusMessage := 'No user found';
        RETURN;
    END IF;

    insert into sessões values(sessõesseq.nextval, user_id, in_sessionid,sysdate);
    commit;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'No user found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;


--Totais


CREATE OR REPLACE  VIEW GETTOTAISBYUSER AS
  select t.id as "total_id" ,u.id as "utilizador_id", nome, valor from totais t left join utilizadores u on t.utilizador_id = u.id;



create or replace PROCEDURE addTotais (
    in_username IN  VARCHAR2,
    in_nome IN VARCHAR2,
    in_valor IN NUMBER,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS

user_id number;

BEGIN

    user_id := -1;


    SELECT id
    INTO   user_id
    FROM   utilizadores
    WHERE  username = in_username;

    IF user_id = -1 then
        statusCode := 200;
        statusMessage := 'No user found';
        RETURN;
    END IF;

    insert into totais values(totaisseq.nextval, user_id, in_nome, in_valor);

    statusCode := 200;
    statusMessage := 'Sucess';

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'No total found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;



create or replace PROCEDURE updateTotais (
    in_id IN  NUMBER,
    in_nome IN VARCHAR2,
    in_valor IN NUMBER,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS

TotalId number;

BEGIN

    TotalId := -1;


    SELECT id
    INTO   TotalId
    FROM   totais
    WHERE  id = in_id;

    IF TotalId = -1 then
        statusCode := 200;
        statusMessage := 'No total found';
        RETURN;
    END IF;

   update totais set nome = in_nome , valor = in_valor where id = in_id;

    statusCode := 200;
    statusMessage := 'Sucess';

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'No total found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;


create or replace PROCEDURE deleteTotais (
    in_id IN  NUMBER,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS

TotalId number;

BEGIN

    TotalId := -1;


    SELECT id
    INTO   TotalId
    FROM   totais
    WHERE  id = in_id;

    IF TotalId = -1 then
        statusCode := 200;
        statusMessage := 'No total found';
        RETURN;
    END IF;

  delete from totais where id = in_id;

    statusCode := 200;
    statusMessage := 'Sucess';

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'No total found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;




-------------------------------------------


/*
DECLARE
    statuscode NUMBER;
    statusmessage varchar(255);
BEGIN
    addTotais('admin', 'teste', 1.2,statuscode,statusmessage);
    DBMS_OUTPUT.PUT_LINE('Status: ' || statuscode || ' Message: ' || statusmessage);
END;


*/



