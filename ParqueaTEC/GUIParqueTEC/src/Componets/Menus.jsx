import * as React from 'react';
import ListItemButton from '@mui/material/ListItemButton';
import ListItemIcon from '@mui/material/ListItemIcon';
import ListItemText from '@mui/material/ListItemText';
import ListSubheader from '@mui/material/ListSubheader';
import Toolbar from '@mui/material/Toolbar';
import { Typography } from '@mui/material/';
import { MenuAdmin } from '../Constans/MenuSettings';
import { Link } from "react-router-dom";




export function Menus(props) {

  const menu = MenuAdmin;
  const menus = [];
  menus.push(<Toolbar key ={new String("Menu","Toolbar")}/>);
  for (var nombresubmenu in menu)
  { 
    var submenu = menu[nombresubmenu]
    menus.push(
      <React.Fragment key ={new String(submenu["Label"],"RF")}>
          <ListSubheader key ={new String(submenu["Label"],"Header")} sx={{
                  marginLeft: '5px',
                  ...(props),
                }}  > 
                <Typography key ={new String(submenu["Label"],"Label")} 
                    component="h4"
                    variant="h"
                    color="inherit"
                    noWrap
                    sx={{ flexGrow: 1 }}>
                  {submenu["Label"]}
                </Typography>
          </ListSubheader>
      </React.Fragment>
      );
      for (var nombreopcion in submenu["Opciones"])
      { 
        var opcion = submenu["Opciones"][nombreopcion] 
        var link = "/home/"+nombreopcion+nombresubmenu
        link = link.toLowerCase()
        console.log(link) 
        menus.push(
          <React.Fragment key ={new String(opcion["name"],link,"RF")}>
            <ListItemButton key ={new String(opcion["name"],link)} component={Link} to={link}>
              <ListItemIcon key ={new String(opcion["icon"],submenu)} sx={{marginLeft: '16px'}}>
                {opcion["icon"]}
              </ListItemIcon>
              <ListItemText key ={new String(opcion["name"],submenu)}
                primaryTypographyProps={{fontSize:"80%"} }
                primary={opcion["name"]}
                />
            </ListItemButton>
          </React.Fragment>)
      }

  };
  return (menus);
}
