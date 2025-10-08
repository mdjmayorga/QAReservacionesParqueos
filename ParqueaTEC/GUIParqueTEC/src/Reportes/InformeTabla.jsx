import * as React from 'react';
import { Container } from '@mui/material';
import { DataGrid } from '@mui/x-data-grid';
import Paper from '@mui/material/Paper';
import Typography from '@mui/material/Typography';
import Grid from '@mui/material/Grid';


export function Listar({tipo, titulo}) {
    
    const [lineas, setlineas] = React.useState([]);
    const [id, setId] = React.useState(0);
    
    var columns;
    var rows;
    console.log(tipo)
    if(tipo=="Funcionario")
    {
        rows = [{"id":1,"cedula":"19-757-7629","nombre":"Martguerita","apellido1":"Pedycan","apellido2":"Eltune","telefono":"338-792-2738","correo1":"meltune0@wiley.com","correo2":"meltune0@nytimes.com","dep":"Orientacion y Psicologia","tipo":"Administrativo","discapacidad":"No"},
                {"id":2,"cedula":"26-217-7894","nombre":"Kermit","apellido1":"Elcome","apellido2":"Atkin","telefono":"334-875-8031","correo1":"katkin1@godaddy.com","correo2":"katkin1@feedburner.com","dep":"Orientacion y Psicologia","tipo":"Jefatura","discapacidad":"Si"},
                {"id":3,"cedula":"18-296-9410","nombre":"Odele","apellido1":"Matuszyk","apellido2":"Blount","telefono":"178-709-3082","correo1":"oblount2@blog.com","correo2":"oblount2@cbsnews.com","dep":"Escuela de Computacion","tipo":"Administrativo","discapacidad":"Si"},
                {"id":4,"cedula":"79-303-9414","nombre":"Alphonso","apellido1":"Bufton","apellido2":"Canton","telefono":"560-948-3304","correo1":"acanton3@privacy.gov.au","correo2":"acanton3@tripod.com","dep":"Admision y Registro","tipo":"Docente","discapacidad":"Si"},
                {"id":5,"cedula":"54-320-2035","nombre":"Mira","apellido1":"Bonnell","apellido2":"Holmyard","telefono":"686-813-4711","correo1":"mholmyard4@cafepress.com","correo2":"mholmyard4@clickbank.net","dep":"Admision y Registro","tipo":"Jefatura","discapacidad":"Si"}]
                
        columns = [
            { field: 'cedula', headerName: 'Cedula', width: 150 },
            { field: 'nombre', headerName: 'Nombre' ,width: 50 },
            { field: 'apellido1', headerName: 'Apedillo 1', width: 120},
            { field: 'apellido2', headerName: 'Apedillo 2' , width: 120},
            { field: 'telefono', headerName: 'Telefono', width: 150},
            { field: 'correo1', headerName: 'Correo Institucional', width: 250 },
            { field: 'correo2', headerName: 'Correo Alterno', width: 250 },
            { field: 'dep', headerName: 'Departamento' , width: 250},
            { field: 'tipo', headerName: 'Tipo Funcionario', width: 150 },
            { field: 'discapacidad', headerName: 'Discapacidad', width: 150 }
            ];
    }
    else{
        if(tipo=="Estacionamiento")
        {
            columns = [
                { field: 'id', headerName: 'Id',width: 50 },
                { field: 'nombre', headerName: 'Nombre' ,width: 150},
                { field: 'tipo', headerName: 'Tipo Estacionamiento', width: 200},
              ];
        
            rows = [
                    {id:1, "nombre":"Rectoria","tipo":"Propio"},
                    {id:2, "nombre":"Visitas","tipo":"Propio"},
                    {id:3, "nombre":"La Guaria","tipo":"Contratado"},
                    {id:4, "nombre":"Parqueo Amon","tipo":"Contratado"},
                ]
        }
        else
        {
            columns = [
                { field: 'hora', headerName: 'Hora',width: 70},
                { field: 'Lunes', headerName: 'Lunes' ,  width: 100 },
                { field: 'Martes', headerName: 'Martes' ,  width: 100 },
                { field: 'Miercoles', headerName: 'Miercoles' ,  width:100 },
                { field: 'Jueves', headerName: 'Jueves' ,  width:100 },
                { field: 'Viernes', headerName: 'Viernes' ,  width:100 },
                { field: 'Sabado', headerName: 'Sabado' ,  width:100 },
                { field: 'Domingo', headerName: 'Domingo' ,  width: 80 },
              ];


            rows = [{"id":1,"hora":6,"Lunes":46,"Martes":93,"Miercoles":78,"Jueves":80,"Viernes":52,"Sabado":99,"Domingo":53},
            {"id":2,"hora":7,"Lunes":37,"Martes":69,"Miercoles":7,"Jueves":48,"Viernes":32,"Sabado":65,"Domingo":43},
            {"id":3,"hora":8,"Lunes":67,"Martes":6,"Miercoles":24,"Jueves":10,"Viernes":2,"Sabado":8,"Domingo":29},
            {"id":4,"hora":9,"Lunes":12,"Martes":38,"Miercoles":87,"Jueves":19,"Viernes":20,"Sabado":43,"Domingo":68},
            {"id":5,"hora":10,"Lunes":17,"Martes":64,"Miercoles":26,"Jueves":97,"Viernes":83,"Sabado":65,"Domingo":9},
            {"id":6,"hora":11,"Lunes":60,"Martes":100,"Miercoles":34,"Jueves":16,"Viernes":27,"Sabado":91,"Domingo":13},
            {"id":7,"hora":12,"Lunes":82,"Martes":31,"Miercoles":29,"Jueves":68,"Viernes":74,"Sabado":97,"Domingo":67},
            {"id":8,"hora":13,"Lunes":18,"Martes":18,"Miercoles":92,"Jueves":32,"Viernes":86,"Sabado":4,"Domingo":24},
            {"id":9,"hora":14,"Lunes":68,"Martes":41,"Miercoles":40,"Jueves":65,"Viernes":15,"Sabado":92,"Domingo":15},
            {"id":10,"hora":15,"Lunes":4,"Martes":53,"Miercoles":19,"Jueves":10,"Viernes":49,"Sabado":38,"Domingo":35},
            {"id":11,"hora":16,"Lunes":46,"Martes":33,"Miercoles":15,"Jueves":35,"Viernes":91,"Sabado":26,"Domingo":66},
            {"id":12,"hora":17,"Lunes":5,"Martes":17,"Miercoles":7,"Jueves":76,"Viernes":55,"Sabado":63,"Domingo":44},
            {"id":13,"hora":18,"Lunes":64,"Martes":19,"Miercoles":4,"Jueves":21,"Viernes":54,"Sabado":65,"Domingo":63},
            {"id":14,"hora":19,"Lunes":17,"Martes":77,"Miercoles":54,"Jueves":96,"Viernes":53,"Sabado":98,"Domingo":34},
            {"id":15,"hora":20,"Lunes":82,"Martes":80,"Miercoles":85,"Jueves":35,"Viernes":92,"Sabado":16,"Domingo":44},
            {"id":16,"hora":21,"Lunes":86,"Martes":46,"Miercoles":77,"Jueves":56,"Viernes":53,"Sabado":4,"Domingo":69}]

        }
    }
    const max = maxWidth(columns)
    console.log(max)
    
    return (
        <Paper>
            <Container  sx={{display:"flex", paddingTop:2, paddingBottom:3}} >
                <Grid container spacing={2}>
                    <Grid  item xs={12}>
                        <Typography component="h3" variant="h" color="inherit"  align='center' noWrap sx={{ flexGrow: 1}}>
                            {titulo}
                        </Typography>
                    </Grid>
                    <Grid  item xs={12}>
                        <Container  sx={{display:"flex", justifyContent: "center"}} >
                            <DataGrid style={{height: "70vh" , maxWidth: max }}
                                rows={rows}
                                columns={columns}
                            />
                        </Container>
                    </Grid>
                </Grid>
            </Container>
        </Paper>
  );
}

function maxWidth (columns)
{
    var max = 20
    columns.forEach(element => { max = max+ element.width });
    return (max)
}
