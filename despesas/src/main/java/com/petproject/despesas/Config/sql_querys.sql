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



-- procedures


CREATE OR REPLACE PROCEDURE doLogin (
    in_username IN  VARCHAR2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2,
    out_password        OUT VARCHAR2
)
AS
BEGIN
    SELECT password
    INTO   out_password
    FROM   utilizadores
    WHERE  username = in_username;

    statusCode := 200;
    statusMessage := 'Sucess';

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        out_password := NULL;
        statusCode := 200;
        statusMessage := 'No user found';
    WHEN OTHERS THEN
        out_password := NULL;
        statusCode := 500;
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





-------------------------------------------


/*
DECLARE
    statuscode NUMBER;
    statusmessage varchar(255);
BEGIN
    addType('client',statuscode,statusmessage);
    DBMS_OUTPUT.PUT_LINE('Status: ' || statuscode || ' Message: ' || statusmessage);
END;

*/









// types


  CREATE OR REPLACE FORCE EDITIONABLE VIEW "PETCARE_USER"."GETUSERINFO" ("USERNAME", "FIRSTNAME", "LASTNAME", "TYPE") AS
  select au.username, au.firstname, au.lastname, aut.type from appusers au left join appuserstype aut on aut.id = au.typeid;



create or replace PROCEDURE addType (
    in_type IN  VARCHAR2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   insert into appUserstype values((select NVL((select max(id) + 1 from appUserstype),1) from dual), in_type );

    statusCode := 200;
    statusMessage := 'Sucess';

EXCEPTION
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;



create or replace PROCEDURE deleteType (
    in_type IN  VARCHAR2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   delete from appuserstype where type = in_type;

    IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'Type not found';
    END IF;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Type not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;




create or replace PROCEDURE UpdateType (
    in_type IN  VARCHAR2,
    in_newType IN  VARCHAR2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   update appuserstype set type = in_newtype where type = in_type;

     IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'Type not found';
    END IF;




EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Type not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;



// Users




  CREATE OR REPLACE FORCE EDITIONABLE VIEW "PETCARE_USER"."GETUSERINFO" ("USERNAME", "FIRSTNAME", "LASTNAME", "TYPE") AS
  select au.username, au.firstname, au.lastname, aut.type from appusers au left join appuserstype aut on aut.id = au.typeid;



create or replace PROCEDURE deleteUser (
    in_username IN  VARCHAR2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   delete from appusers where username = in_username;

    IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'User not found';
    END IF;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'User not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;




create or replace PROCEDURE UpdateUser (
    in_Username IN  VARCHAR2,
    in_firstname in varchar2,
    in_lastname in varchar2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   update appusers set firstname = in_firstname, lastname = in_lastname where username = in_username;

     IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'User not found';
    END IF;




EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'User not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;



create or replace PROCEDURE UpdateUserPassword (
    in_Username IN  VARCHAR2,
    in_password IN  VARCHAR2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   update appusers set password = in_password where username = in_username;

     IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'User not found';
    END IF;




EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'User not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;


create or replace PROCEDURE addUser (
    in_username IN  VARCHAR2,
    in_password IN  VARCHAR2,
    in_firstname IN  VARCHAR2,
    in_lastname IN  VARCHAR2,
    in_typeid IN  NUMBER,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   insert into appUsers values(appusersseq.nextval, in_username, in_password,in_typeid, in_firstname, in_lastname );

    statusCode := 200;
    statusMessage := 'Sucess';

EXCEPTION
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;


// species

CREATE OR REPLACE VIEW GETSPECIES  AS
   select * from species ;


create or replace PROCEDURE UpdateSpecies (
    in_id IN  number,
    in_specie in varchar2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   update species set specie = in_specie where id = in_id;

     IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'Specie not found';
    END IF;




EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Specie not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;



create or replace PROCEDURE addSpecie (
    in_specie IN  VARCHAR2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   insert into species values(speciesseq.nextval, in_specie);
   commit;

    statusCode := 200;
    statusMessage := 'Sucess';

EXCEPTION
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;




//PETS

CREATE OR REPLACE FORCE EDITIONABLE VIEW "PETCARE_USER"."GETPETINFO"  AS
   select p.id, name, age, specie, breed from pets p left join species s on s.id = p.species_id;


create or replace PROCEDURE deletePet (
    in_id IN  number,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   delete from pets where id = in_id ;

    IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'Pet not found';
    END IF;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Pet not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;




create or replace PROCEDURE UpdatePet (
    in_id IN  number,
    in_name IN  varchar2,
    in_age in number,
    in_breed in varchar2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   update pets set name = in_name, age = in_age, breed = in_breed  where id = in_id ;

    IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'Pet not found';
    END IF;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Pet not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;




create or replace PROCEDURE CreatePet (
    in_name IN  varchar2,
    in_age in number,
    in_species in number,
    in_breed in varchar2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
    insert into pets values(PETSSEQ.nextval, in_name,in_age, in_species, in_breed);
    statusCode := 200;
    statusMessage := 'Sucess';
    COMMIT;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Pet not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;



//Appointments


CREATE OR REPLACE FORCE EDITIONABLE VIEW "PETCARE_USER"."GETAPOINTEMENTINFO"  AS
   select username, name, appointmentdate from appointments a left join appusers ap on ap.id = a.vetid left join pets p on p.id = a.petid;



create or replace PROCEDURE deleteAppointment (
    in_petid IN  number,
    in_vetid IN  number,
    in_date in date,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   delete from appointments where petid = in_petid and vetid = in_vetid and appointmentdate = in_date ;

    IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'Appointment not found';
    END IF;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Appointment not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;




create or replace PROCEDURE UpdateAppointment (
    in_petid IN  number,
    in_vetid IN  number,
    in_date in date,
    in_newdate in date,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   update appointments set appointmentdate = in_newdate  where petid = in_petid and vetid = in_vetid and appointmentdate = in_date ;

    IF SQL%ROWCOUNT > 0 THEN
          statusCode := 200;
          statusMessage := 'Sucess';
        COMMIT;
    ELSE
          statusCode := 200;
          statusMessage := 'Appointment not found';
    END IF;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Appointment not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;




create or replace PROCEDURE CreateAppointment (
    in_petid IN  number,
    in_vetid IN  number,
    in_date in date,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
   insert into appointments values(appointmentsseq.nextval,in_vetid, in_petid, in_date );

    statusCode := 200;
    statusMessage := 'Sucess';
    COMMIT;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Appointment not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;


//vacines

CREATE OR REPLACE FORCE EDITIONABLE VIEW "PETCARE_USER"."GETVACINATIONHISTORYINFO"  AS
   select p.id, name, age, breed, s.vacine, s.vacination_date from pets p left join vacination_history s on p.id = s.petid;

create or replace PROCEDURE CreateVacine (
    in_petid IN  number,
    in_date in date,
    in_vacine in varchar2,
    statusCode     OUT NUMBER,
    statusMessage  OUT VARCHAR2
)
AS
BEGIN
    insert into vacination_history values(in_petid, in_date,in_vacine);
    statusCode := 200;
    statusMessage := 'Sucess';
    COMMIT;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        statusCode := 200;
        statusMessage := 'Pet not found';
    WHEN OTHERS THEN
        statusCode := 500;
        statusMessage := 'Error: ' || SQLERRM;
        DBMS_OUTPUT.PUT_LINE('Error: ' || SQLERRM);
END;
