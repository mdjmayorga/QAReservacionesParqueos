import * as React from 'react';
import Table from '@mui/material/Table';
import TableBody from '@mui/material/TableBody';
import TableCell from '@mui/material/TableCell';
import TableHead from '@mui/material/TableHead';
import TableRow from '@mui/material/TableRow';
import Typography from '@mui/material/Typography';
import TableContainer from '@mui/material/TableContainer';
import Paper from '@mui/material/Paper';

export function Tabla(props) {
    return (
    <React.Fragment>
            <Typography component="h3" variant="h" color="inherit"  align='center' noWrap sx={{ flexGrow: 1, paddingTop: 3}}>
                {props.Titulo}
            </Typography>
            <Table size="small">
                <TableHead>
                <TableRow>
                    {generarCeldas(props.Encabezado)}
                </TableRow>
                </TableHead>
                <TableBody>
                    {procesarFilas(props.Filas)}
                </TableBody>
            </Table>
    </React.Fragment>
  );
}


function generarCeldas (celdas)
{
    var reactCode = []
    for (var item in celdas)
    {
        console.log(celdas[item])
        reactCode.push(<TableCell>{celdas[item]}</TableCell>)
    }
    return (reactCode)
}
function procesarFilas(filas)
{
    var reactCode = []
    for (var item in filas)
    {
        console.log(filas[item])
        reactCode.push( <TableRow key={filas[item][0]}>
                            {generarCeldas(filas[item])}
                        </TableRow>)
    }
    return (reactCode)
}

{/*  */}