import React from "react";
import Typography from '@mui/material/Typography';
import { Container } from '@mui/material';
import Paper from '@mui/material/Paper';
import Grid from '@mui/material/Grid';
import { Listar } from "./InformeTabla.jsx"
import {LineChart,ResponsiveContainer, Line, XAxis, YAxis, CartesianGrid, Tooltip, Legend} from "recharts";

const data = [
    {Dia: "Lunes",
        Datos:[
        {"hora":6,"cantidad":42},
        {"hora":7,"cantidad":83},
        {"hora":8,"cantidad":78},
        {"hora":9,"cantidad":48},
        {"hora":10,"cantidad":39},
        {"hora":11,"cantidad":39},
        {"hora":12,"cantidad":64},
        {"hora":13,"cantidad":54},
        {"hora":14,"cantidad":89},
        {"hora":15,"cantidad":53},
        {"hora":16,"cantidad":97},
        {"hora":17,"cantidad":52},
        {"hora":18,"cantidad":69},
        {"hora":19,"cantidad":5},
        {"hora":20,"cantidad":61},
        {"hora":21,"cantidad":70}]},
    {Dia: "Martes",
        Datos:[
        {"hora":6,"cantidad":19},
        {"hora":7,"cantidad":81},
        {"hora":8,"cantidad":25},
        {"hora":9,"cantidad":67},
        {"hora":10,"cantidad":44},
        {"hora":11,"cantidad":63},
        {"hora":12,"cantidad":57},
        {"hora":13,"cantidad":35},
        {"hora":14,"cantidad":13},
        {"hora":15,"cantidad":29},
        {"hora":16,"cantidad":52},
        {"hora":17,"cantidad":26},
        {"hora":18,"cantidad":60},
        {"hora":19,"cantidad":54},
        {"hora":20,"cantidad":3},
        {"hora":21,"cantidad":37}]},
    {Dia: "Miercoles",
        Datos:[
        {"hora":6,"cantidad":19},
        {"hora":7,"cantidad":81},
        {"hora":8,"cantidad":25},
        {"hora":9,"cantidad":67},
        {"hora":10,"cantidad":44},
        {"hora":11,"cantidad":63},
        {"hora":12,"cantidad":57},
        {"hora":13,"cantidad":35},
        {"hora":14,"cantidad":13},
        {"hora":15,"cantidad":29},
        {"hora":16,"cantidad":52},
        {"hora":17,"cantidad":26},
        {"hora":18,"cantidad":60},
        {"hora":19,"cantidad":54},
        {"hora":20,"cantidad":3},
        {"hora":21,"cantidad":37}]},
    {Dia: "Jueves",
        Datos:[
        {"hora":6,"cantidad":19},
        {"hora":7,"cantidad":81},
        {"hora":8,"cantidad":25},
        {"hora":9,"cantidad":67},
        {"hora":10,"cantidad":44},
        {"hora":11,"cantidad":63},
        {"hora":12,"cantidad":57},
        {"hora":13,"cantidad":35},
        {"hora":14,"cantidad":13},
        {"hora":15,"cantidad":29},
        {"hora":16,"cantidad":52},
        {"hora":17,"cantidad":26},
        {"hora":18,"cantidad":60},
        {"hora":19,"cantidad":54},
        {"hora":20,"cantidad":3},
        {"hora":21,"cantidad":37}]},
    {Dia: "Viernes",
        Datos:[
        {"hora":6,"cantidad":19},
        {"hora":7,"cantidad":81},
        {"hora":8,"cantidad":25},
        {"hora":9,"cantidad":67},
        {"hora":10,"cantidad":44},
        {"hora":11,"cantidad":63},
        {"hora":12,"cantidad":57},
        {"hora":13,"cantidad":35},
        {"hora":14,"cantidad":13},
        {"hora":15,"cantidad":29},
        {"hora":16,"cantidad":52},
        {"hora":17,"cantidad":26},
        {"hora":18,"cantidad":60},
        {"hora":19,"cantidad":54},
        {"hora":20,"cantidad":3},
        {"hora":21,"cantidad":37}]},
    {Dia: "Sabado",
        Datos:[
        {"hora":6,"cantidad":19},
        {"hora":7,"cantidad":81},
        {"hora":8,"cantidad":25},
        {"hora":9,"cantidad":67},
        {"hora":10,"cantidad":44},
        {"hora":11,"cantidad":63},
        {"hora":12,"cantidad":57},
        {"hora":13,"cantidad":35},
        {"hora":14,"cantidad":13},
        {"hora":15,"cantidad":29},
        {"hora":16,"cantidad":52},
        {"hora":17,"cantidad":26},
        {"hora":18,"cantidad":60},
        {"hora":19,"cantidad":54},
        {"hora":20,"cantidad":3},
        {"hora":21,"cantidad":37}]},
     {Dia: "Domingo",
        Datos:[
        {"hora":6,"cantidad":19},
        {"hora":7,"cantidad":81},
        {"hora":8,"cantidad":25},
        {"hora":9,"cantidad":67},
        {"hora":10,"cantidad":44},
        {"hora":11,"cantidad":63},
        {"hora":12,"cantidad":57},
        {"hora":13,"cantidad":35},
        {"hora":14,"cantidad":13},
        {"hora":15,"cantidad":29},
        {"hora":16,"cantidad":52},
        {"hora":17,"cantidad":26},
        {"hora":18,"cantidad":60},
        {"hora":19,"cantidad":54},
        {"hora":20,"cantidad":3},
        {"hora":21,"cantidad":37}]},
]


export function FranjaHoraria() {
  
    console.log(data[1])
    return (
        <Container  sx={{display:"flex" , paddingTop:2, paddingBottom:2}} >
                <Grid container spacing={2} >
                    <Grid  item xs={12}><Listar titulo={"Estadisticos de Franja Horaria"}/></Grid>
                    <Grid  item xs={12}> {contenedorGraficos()}</Grid>
                </Grid>  
        </Container>
  );
}

function contenedorGraficos()
{
 return (
    
            <Grid container spacing={2} >
                {data.map((linea) => grafico(linea) )}
            </Grid>  
        );
}

function grafico(data)
{
    return(
        
        <Grid  key={data["Dia"]+"grid0"} item xs={12} md={4} >
            <Paper  >
                <Container   sx={{display:"flex" , paddingBottom:2}} >
                    <Grid  container>
                        <Grid   item xs={12}>
                            <h4>{data["Dia"]}</h4>
                        </Grid>
                        <Grid item xs={12}>
                            <ResponsiveContainer  width="100%" height={200}>
                                <LineChart 
                                    width={500}
                                    height={200}
                                    data={data["Datos"]}
                                    margin={{
                                    top: 10,
                                    right: 30,
                                    left: 0,
                                    bottom: 0,
                                    }}>
                                    <CartesianGrid strokeDasharray="3 3" />
                                    <XAxis dataKey="hora" />
                                    <YAxis />
                                    <Tooltip />
                                    <Line type="monotone" dataKey="cantidad" stroke="#82ca9d" fill="#00FF00" />
                                </LineChart>
                            </ResponsiveContainer>
                        </Grid>
                    </Grid>
                </Container>
            </Paper>
        </Grid>  
        
    )
}


{/* <Line type="monotone" dataKey="Lunes" stroke="#CCFF00" />
      <Line type="monotone" dataKey="Martes" stroke="#CC6600" />
      <Line type="monotone" dataKey="Miercoles" stroke="#CC0000"/>
      <Line type="monotone" dataKey="Jueves" stroke="#669900"/>
      <Line type="monotone" dataKey="Viernes" stroke="#00FF00"/>
      <Line type="monotone" dataKey="Sabado" stroke="#000066"/>
      <Line type="monotone" dataKey="Domingo" stroke="#663300"/> */}


    