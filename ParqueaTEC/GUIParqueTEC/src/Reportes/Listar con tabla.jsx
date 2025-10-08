import * as React from 'react';
import { Container } from '@mui/material';
import { DataGrid } from '@mui/x-data-grid';
import Paper from '@mui/material/Paper';
import Typography from '@mui/material/Typography';
import Grid from '@mui/material/Grid';
import {Tabla} from "../Componets/Tabla.jsx"


export function Listar({tipo, titulo}) {
    
    const [lineas, setlineas] = React.useState([]);
    const [id, setId] = React.useState(0);
    
    var columns;
    var rows;
    console.log(tipo)
    if(tipo=="Funcionario")
    {
        rows = [
            [1, '66-342-8397', 'Terrye', 'Hrinchenko', 'Grzegorek', '450-320-3462', 'tgrzegorek0@shutterfly.com', 'tgrzegorek0@creativecommons.org', 'Escuela de Quimica', 'Docente', 'Si'],
            [2, '17-325-9832', 'Elias', 'Lomax', 'Sowood', '962-405-0839', 'esowood1@hugedomains.com', 'esowood1@shareasale.com', 'Escuela de Quimica', 'Docente', 'Si'],
            [3, '32-911-3777', 'Galen', 'Bendle', 'Nornable', '690-863-8395', 'gnornable2@istockphoto.com', 'gnornable2@skype.com', 'Admision y Registro', 'Docente', 'No'],
            [4, '93-344-8528', 'Ardyce', 'Plail', 'Wycliffe', '233-312-4069', 'awycliffe3@topsy.com', 'awycliffe3@phpbb.com', 'Escuela de Quimica', 'Administrativo', 'No'],
            [5, '20-184-9392', 'Kynthia', 'Habershon', 'Bramsom', '149-675-5697', 'kbramsom4@deviantart.com', 'kbramsom4@ycombinator.com', 'Orientacion y Psicologia', 'Jefatura', 'Si'],
            [6, '43-671-9725', 'Jillayne', 'Samsworth', 'Janouch', '100-826-4811', 'jjanouch5@ameblo.jp', 'jjanouch5@oakley.com', 'Orientacion y Psicologia', 'Docente', 'Si'],
            [7, '32-233-4000', 'Yvette', 'Wisniewski', 'Syncke', '576-178-5503', 'ysyncke6@flickr.com', 'ysyncke6@drupal.org', 'Escuela de Quimica', 'Jefatura', 'Si'],
            [8, '06-682-0239', 'Alina', 'Louth', 'Salzberger', '596-767-7582', 'asalzberger7@cmu.edu', 'asalzberger7@ucla.edu', 'Escuela de Quimica', 'Jefatura', 'No'],
            [9, '78-154-1150', 'Emily', 'Westnedge', 'Gubbins', '727-777-0167', 'egubbins8@yale.edu', 'egubbins8@purevolume.com', 'Escuela de Computacion', 'Administrativo', 'Si'],
            [10, '40-227-6675', 'Ripley', 'Jarley', 'Eastridge', '246-217-7259', 'reastridge9@is.gd', 'reastridge9@issuu.com', 'Escuela de Quimica', 'Administrativo', 'Si'],
            [11, '36-969-0117', 'Lexy', 'McKleod', 'Vasilmanov', '277-676-5033', 'lvasilmanova@hc360.com', 'lvasilmanova@discovery.com', 'Orientacion y Psicologia', 'Administrativo', 'Si'],
            [12, '46-831-7630', 'Corny', 'Carvilla', 'Lawler', '812-371-9806', 'clawlerb@google.co.uk', 'clawlerb@pagesperso-orange.fr', 'Admision y Registro', 'Jefatura', 'No'],
            [13, '65-887-1918', 'Barbra', 'McCritichie', 'Masi', '782-158-8333', 'bmasic@scientificamerican.com', 'bmasic@scribd.com', 'Orientacion y Psicologia', 'Docente', 'Si'],
            [14, '05-252-8833', 'Coriss', 'Riguard', 'Bavister', '913-786-6131', 'cbavisterd@163.com', 'cbavisterd@cocolog-nifty.com', 'Escuela de Computacion', 'Jefatura', 'Si'],
            [15, '41-161-4255', 'Josefa', 'Blatchford', 'Cooksey', '742-455-0373', 'jcookseye@yellowpages.com', 'jcookseye@admin.ch', 'Orientacion y Psicologia', 'Jefatura', 'No'],
            [16, '20-946-9488', 'Chen', 'Gadie', 'Kyngdon', '419-762-9943', 'ckyngdonf@scribd.com', 'ckyngdonf@simplemachines.org', 'Orientacion y Psicologia', 'Administrativo', 'No'],
            [17, '20-755-3560', 'Darryl', 'Shearsby', 'BoHlingolsen', '351-557-8308', 'dbohlingolseng@mapquest.com', 'dbohlingolseng@gov.uk', 'Escuela de Computacion', 'Administrativo', 'No'],
            [18, '70-365-7979', 'Patience', 'Dymocke', 'Kort', '212-445-2681', 'pkorth@irs.gov', 'pkorth@nih.gov', 'Orientacion y Psicologia', 'Jefatura', 'Si'],
            [19, '29-232-7010', 'Celinka', 'Goathrop', 'Stansell', '981-867-1127', 'cstanselli@t.co', 'cstanselli@amazon.de', 'Orientacion y Psicologia', 'Docente', 'No'],
            [20, '32-485-3282', 'Dorise', 'Mazey', 'Capelin', '188-261-3773', 'dcapelinj@psu.edu', 'dcapelinj@noaa.gov', 'Admision y Registro', 'Docente', 'No'],
            [21, '25-637-8029', 'Lothario', 'Whorall', 'Roscrigg', '205-922-4559', 'lroscriggk@omniture.com', 'lroscriggk@reverbnation.com', 'Escuela de Computacion', 'Docente', 'No'],
            [22, '67-812-9404', 'Maribel', 'Le Claire', 'Skirven', '643-708-1488', 'mskirvenl@mit.edu', 'mskirvenl@163.com', 'Escuela de Quimica', 'Administrativo', 'No'],
            [23, '12-055-7367', 'Antone', 'Bruhnicke', 'Attwoull', '610-845-4672', 'aattwoullm@ask.com', 'aattwoullm@freewebs.com', 'Admision y Registro', 'Administrativo', 'No'],
            [24, '91-141-3413', 'Emalee', 'Randalson', 'Coon', '147-317-9277', 'ecoonn@rediff.com', 'ecoonn@vkontakte.ru', 'Escuela de Quimica', 'Jefatura', 'No'],
            [25, '41-256-6764', 'Christy', 'de Copeman', 'Mate', '917-776-5487', 'cmateo@instagram.com', 'cmateo@nasa.gov', 'Orientacion y Psicologia', 'Jefatura', 'Si'],
            [26, '18-954-6230', 'Stephannie', 'Eyles', 'Lyons', '646-662-2575', 'slyonsp@imgur.com', 'slyonsp@creativecommons.org', 'Admision y Registro', 'Jefatura', 'Si'],
            [27, '09-888-9413', 'Staford', 'Negal', 'Chene', '712-716-8679', 'scheneq@g.co', 'scheneq@tinypic.com', 'Escuela de Computacion', 'Docente', 'Si'],
            [28, '25-025-5479', 'Traver', 'Tedorenko', 'Georgiev', '745-679-8259', 'tgeorgievr@opera.com', 'tgeorgievr@jimdo.com', 'Escuela de Computacion', 'Administrativo', 'No'],
            [29, '51-542-7157', 'Gipsy', 'Ethelston', 'Venard', '530-179-4495', 'gvenards@fastcompany.com', 'gvenards@alexa.com', 'Admision y Registro', 'Jefatura', 'No'],
            [30, '47-066-1648', 'Madelena', 'Rosenblatt', 'Matiasek', '128-822-0728', 'mmatiasekt@alibaba.com', 'mmatiasekt@spotify.com', 'Escuela de Quimica', 'Jefatura', 'Si'],
        ]
                
        columns = ["id", "cedula", "nombre", "apellido1", "apellido2", "telefono", "correo1", "correo2", "dep", "tipo", "discapacidad"];
    }
    else{
        if(tipo=="Estacionamiento")
        {
            columns = ['Id','Nombre','Tipo Estacionamiento'];
        
            rows = [
                [1, "Rectoria","Propio"],
                [2,"Visitas","Propio"],
                [3,"La Guaria","Contratado"],
                [4,"Parqueo Amon","Contratado"],
            ]
        }
        else
        {
            columns = ["id","hora","Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingos"];

            rows = [
                [1,6,44,52,9,33,87,20,18],
                [2,7,88,96,96,59,2,32,77],
                [3,8,92,25,33,43,87,78,43],
                [4,9,32,60,61,24,2,63,42],
                [5,10,78,57,63,36,22,20,82],
                [6,11,90,85,94,99,42,17,6],
                [7,12,68,47,76,7,32,41,8],
                [8,13,42,40,84,66,57,48,46],
                [9,14,8,22,72,36,45,15,3],
                [10,15,29,83,4,28,38,20,71],
                [11,16,47,43,56,9,79,53,100],
                [12,17,74,68,34,43,74,4,23],
                [13,18,14,15,45,3,61,88,100],
                [14,19,83,28,26,46,2,23,14],
                [15,20,78,27,10,34,74,59,98],
                [16,21,89,31,82,14,42,38,53]
            ]

        }
    }
    
    return (
        <Paper>
            <Container  sx={{display:"flex" ,paddingTop:2, paddingBottom:3}} >
                <Grid container spacing={2}>
                    <Grid  item xs={12}>
                        <Typography component="h3" variant="h" color="inherit"  align='center' noWrap sx={{ flexGrow: 1}}>
                            {titulo}
                        </Typography>
                    </Grid>
                    <Grid  item xs={12}>
                        <Tabla Titulo={tipo} Encabezado={columns} Filas={rows}/>
                    </Grid>
                </Grid>
            </Container>
        </Paper>
  );
}


