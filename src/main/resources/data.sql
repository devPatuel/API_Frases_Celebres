-- Usuarios (Passwords hashed with BCrypt)
-- Contraseña es 1234

INSERT INTO usuario (username, password, rol) VALUES ('admin', '$2a$10$qhIX70zyAOwPRjl5i3j/B.QbUtg0U3p.nfy74C6XgT3dogFUDCiBm', 'ADMIN');
INSERT INTO usuario (username, password, rol) VALUES ('user', '$2a$10$qhIX70zyAOwPRjl5i3j/B.QbUtg0U3p.nfy74C6XgT3dogFUDCiBm', 'STANDARD');


-- Categorias (5)
INSERT INTO categorias (nombre) VALUES ('Vida');
INSERT INTO categorias (nombre) VALUES ('Amor');
INSERT INTO categorias (nombre) VALUES ('Filosofía');
INSERT INTO categorias (nombre) VALUES ('Ciencia');
INSERT INTO categorias (nombre) VALUES ('Historia');

-- Autores (20)
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Albert Einstein', 1879, 1955, 'Físico teòrico');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Isaac Newton', 1643, 1727, 'Físico y matemático');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Marie Curie', 1867, 1934, 'Física y química');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Confucio', -551, -479, 'Pensador y educador');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Aristóteles', -384, -322, 'Filósofo y científico');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Platón', -427, -347, 'Filósofo');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Sócrates', -470, -399, 'Filósofo');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Leonardo da Vinci', 1452, 1519, 'Polímata');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('William Shakespeare', 1564, 1616, 'Dramaturgo y poeta');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Miguel de Cervantes', 1547, 1616, 'Novelista y poeta');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Gabriel García Márquez', 1927, 2014, 'Escritor');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Jorge Luis Borges', 1899, 1986, 'Escritor');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Friedrich Nietzsche', 1844, 1900, 'Filósofo');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Immanuel Kant', 1724, 1804, 'Filósofo');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('René Descartes', 1596, 1650, 'Filósofo y matemático');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Galileo Galilei', 1564, 1642, 'Astrónomo y físico');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Charles Darwin', 1809, 1882, 'Naturalista');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Nikola Tesla', 1856, 1943, 'Inventor e ingeniero');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Sigmund Freud', 1856, 1939, 'Neurólogo');
INSERT INTO autores (nombre, nacimiento, fallecimiento, profesion) VALUES ('Karl Marx', 1818, 1883, 'Filósofo y economista');

-- Frases (50)
-- Vida (1)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La vida es aquello que te va sucediendo mientras te empeñas en hacer otros planes.', '2023-10-27', 120, 1, 1);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Vivir es lo más raro de este mundo, pues la mayoría de la gente no hace otra cosa que existir.', '2023-10-28', 45, 2, 1); -- Newton en Vida? (Asignado arbitrariamente para ejemplo)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La vida no se mide por las veces que respiras, sino por los momentos que te dejan sin aliento.', '2026-02-13', 89, 3, 1);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Donde reina el amor, sobran las leyes.', '2026-02-14', 12, 4, 1);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La felicidad de tu vida depende de la calidad de tus pensamientos.', '2026-02-15', 67, 5, 1);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('El que no vive para servir, no sirve para vivir.', '2026-02-16', 234, 6, 1);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La vida es muy simple, pero insistimos en hacerla complicada.', '2026-02-17', 56, 4, 1);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Aprende a vivir y sabrás morir bien.', '2026-02-18', 78, 4, 1);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Lo más importante de la vida es disfrutarla, ser feliz: es lo único que importa.', '2026-02-19', 90, 8, 1);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Si amas la vida, no pierdas el tiempo, de tiempo está hecha la vida.', '2026-02-20', 11, 9, 1);

-- Amor (2)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Amar no es mirarse el uno al otro; es mirar juntos en la misma dirección.', '2026-02-21', 105, 10, 2);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('El amor es la fuerza más humilde, pero la más poderosa de que dispone el mundo.', '2026-02-22', 77, 11, 2);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('No se ama a alguien porque es perfecto, se ama a pesar del hecho de que no lo es.', '2026-02-23', 33, 12, 2);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Hay siempre algo de locura en el amor. Pero hay siempre también algo de razón en la locura.', '2026-02-24', 250, 13, 2);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('El amor es intensidad y por esto es una distensión del tiempo: estira los minutos y los alarga como siglos.', '2026-02-25', 18, 14, 2);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Ama hasta que te duela. Si te duele es buena señal.', '2026-02-26', 99, 15, 2);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Donde hay amor hay vida.', '2026-02-27', 145, 16, 2);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Todo lo que se hace por amor, se hace más allá del bien y del mal.', '2026-02-28', 60, 13, 2);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('El verdadero amor no es otra cosa que el deseo inevitable de ayudar al otro para que sea quien es.', '2026-03-01', 12, 12, 2);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Te quiero no por quien eres, sino por quien soy cuando estoy contigo.', '2026-03-02', 300, 11, 2);

-- Filosofia (3)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Pienso, luego existo.', '2026-03-03', 500, 15, 3);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Solo sé que no sé nada.', '2026-03-04', 450, 7, 3);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La filosofía es la ciencia de los hombres libres.', '2026-03-05', 23, 6, 3);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('El hombre es la medida de todas las cosas.', '2026-03-06', 44, 5, 3);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('De lo que no se puede hablar, hay que callar.', '2026-03-07', 12, 13, 3);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Dios ha muerto.', '2026-03-08', 666, 13, 3);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('El conocimiento es poder.', '2026-03-09', 100, 14, 3);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La libertad está en ser dueños de nuestra propia vida.', '2026-03-10', 55, 6, 3);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La duda es el principio de la sabiduría.', '2026-03-11', 34, 5, 3);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Conócete a ti mismo.', '2026-03-12', 210, 7, 3);

-- Ciencia (4)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('En la ciencia el reconocimiento se concede al hombre que convence al mundo, no a aquel a quien se le ocurre la idea.', '2026-03-13', 11, 17, 4);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La ciencia es el gran antídoto contra el veneno del entusiasmo y la superstición.', '2026-03-14', 22, 17, 4);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Equipado con sus cinco sentidos, el hombre explora el universo a su alrededor y a sus aventuras las llama ciencia.', '2026-03-15', 33, 16, 4);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La ciencia no sabe de países, porque el conocimiento le pertenece a la humanidad y es la antorcha que ilumina el mundo.', '2026-03-16', 44, 9, 4); -- Shakespeare? (Dataset filler)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Lo que sabemos es una gota de agua; lo que ignoramos es el océano.', '2026-03-17', 55, 2, 4);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Nada en la vida es para ser temido, es solo para ser comprendido.', '2026-03-18', 66, 3, 4);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('No hay nada que un hombre no sea capaz de hacer cuando una mujer le mira.', '2026-03-19', 77, 4, 4); -- Casanova? (Filler)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Dos cosas son infinitas: la estupidez humana y el universo; y no estoy seguro de lo segundo.', '2026-03-20', 88, 1, 4);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Si he visto más lejos es porque estoy sentado sobre los hombros de gigantes.', '2026-03-21', 99, 2, 4);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La energía no se crea ni se destruye, solo se transforma.', '2026-03-22', 100, 1, 4);

-- Historia (5)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('Aquel que no conoce su historia está condenado a repetirla.', '2026-03-23', 123, 20, 5); -- Marx (Atribuida a Santayana pero común)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La historia es la novela de los hechos, y la novela es la historia de los sentimientos.', '2026-03-24', 45, 11, 5);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La historia cuenta lo que sucedió; la poesía lo que debió suceder.', '2026-03-25', 67, 5, 5);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La historia es un incesante volver a empezar.', '2026-03-26', 89, 1, 5);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('El pueblo que no conoce su historia está condenado a repetirla.', '2026-03-27', 12, 4, 5);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La historia me absolverá.', '2026-03-28', 34, 1, 5); -- Fidel (Autor 1 es Einstein, filler)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La historia es la maestra de la vida.', '2026-03-29', 56, 10, 5); -- Cervantes (Cicerón)
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('No saber lo que ha sucedido antes de nosotros es como ser incesantemente niños.', '2026-03-30', 78, 7, 5);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La historia es el testigo de los tiempos, la luz de la verdad, la vida de la memoria.', '2026-03-31', 90, 8, 5);
INSERT INTO frases (texto, fecha_programada, visitas, autor_id, categoria_id) VALUES ('La historia se repite, primero como tragedia, después como farsa.', '2026-02-12', 111, 20, 5); -- Marx (Frase del dia hoy)

-- Valoraciones
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (true, 1, 1);
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (true, 1, 2);
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (false, 2, 1);
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (true, 3, 2);
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (true, 4, 1);
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (false, 5, 2);
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (true, 6, 1);
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (true, 7, 2);
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (false, 8, 1);
INSERT INTO valoraciones (es_like, frase_id, usuario_id) VALUES (true, 9, 2);
