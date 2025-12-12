//package com.arboles.controller;
//
//import com.arboles.model.Arbol;
//import com.arboles.service.ArbolService;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.util.StringUtils;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.File;
//import java.io.IOException;
//
//@Controller
//@RequestMapping("/arboles")
//public class ArbolController {
//
//    private final ArbolService service;
//
//    public ArbolController(ArbolService service) {
//        this.service = service;
//    }
//
//    private static final String STATIC_IMG_DIR = "src/main/resources/static/img/";
//
//    @GetMapping
//    public String listar(Model model) {
//        model.addAttribute("lista", service.listar());
//        return "arboles/lista"; //
//
//    @GetMapping("/nuevo")
//    public String nuevoForm(Model model) {
//        model.addAttribute("arbol", new Arbol());
//        model.addAttribute("modo", "crear");
//        return "arboles/formulario"; 
//    }
//
//    @PostMapping
//    public String crear(@ModelAttribute Arbol arbol,
//                        @RequestParam("archivoImagen") MultipartFile archivo) throws IOException {
//        String ruta = guardarImagenSiViene(archivo);
//        if (ruta != null) arbol.setImagen(ruta);
//        service.crear(arbol);
//        return "redirect:/arboles";
//    }
//
//    @GetMapping("/editar/{id}")
//    public String editarForm(@PathVariable int id, Model model) {
//        Arbol a = service.obtener(id);
//        if (a == null) return "redirect:/arboles";
//        model.addAttribute("arbol", a);
//        model.addAttribute("modo", "editar");
//        return "arboles/formulario";
//    }
//
//    @PostMapping("/actualizar/{id}")
//    public String actualizar(@PathVariable int id,
//                             @ModelAttribute Arbol arbol,
//                             @RequestParam("archivoImagen") MultipartFile archivo) throws IOException {
//        arbol.setId(id);
//        String nuevaRuta = guardarImagenSiViene(archivo);
//        if (nuevaRuta != null) {
//            arbol.setImagen(nuevaRuta);
//        } else {
//            Arbol previo = service.obtener(id);
//            if (previo != null) arbol.setImagen(previo.getImagen());
//        }
//        service.actualizar(arbol);
//        return "redirect:/arboles";
//    }
//
//    @PostMapping("/eliminar/{id}")
//    public String eliminar(@PathVariable int id) {
//        service.eliminar(id);
//        return "redirect:/arboles";
//    }
//
//    private String guardarImagenSiViene(MultipartFile archivo) throws IOException {
//        if (archivo == null || archivo.isEmpty()) return null;
//        new File(STATIC_IMG_DIR).mkdirs();
//        String nombre = StringUtils.cleanPath(archivo.getOriginalFilename());
//        File destino = new File(STATIC_IMG_DIR + nombre);
//        archivo.transferTo(destino);
//        return "img/" + nombre; 
//    }
//}

package com.arboles.controller;

import com.arboles.model.Arbol;
import com.arboles.service.ArbolService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/arboles")
public class ArbolController {

    private final ArbolService service;

    public ArbolController(ArbolService service) {
        this.service = service;
    }

    private static final String STATIC_IMG_DIR = "src/main/resources/static/img/";


    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", service.listar());
        return "arboles/lista";  
    }

    @GetMapping("/nuevo")
    public String nuevoForm(Model model) {
        model.addAttribute("arbol", new Arbol());
        model.addAttribute("modo", "crear");
        return "arboles/formulario";  
    }

    @PostMapping
    public String crear(@ModelAttribute Arbol arbol,
                        @RequestParam("archivoImagen") MultipartFile archivo) throws IOException {
        String ruta = guardarImagenSiViene(archivo);
        if (ruta != null) {
            arbol.setImagen(ruta);
        }
        service.crear(arbol);
        return "redirect:/arboles";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable int id, Model model) {
        Arbol existente = service.obtener(id);
        if (existente == null) {
            return "redirect:/arboles";
        }
        model.addAttribute("arbol", existente);
        model.addAttribute("modo", "editar");
        return "arboles/formulario";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable int id,
                             @ModelAttribute Arbol arbol,
                             @RequestParam("archivoImagen") MultipartFile archivo) throws IOException {
        arbol.setId(id);

        String nuevaRuta = guardarImagenSiViene(archivo);
        if (nuevaRuta != null) {
            arbol.setImagen(nuevaRuta);
        } else {
            Arbol previo = service.obtener(id);
            if (previo != null) {
                arbol.setImagen(previo.getImagen());
            }
        }

        service.actualizar(arbol);
        return "redirect:/arboles";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        service.eliminar(id);
        return "redirect:/arboles";
    }

    private String guardarImagenSiViene(MultipartFile archivo) throws IOException {
        if (archivo == null || archivo.isEmpty()) {
            return null;
        }

        new File(STATIC_IMG_DIR).mkdirs();

        String nombreArchivo = StringUtils.cleanPath(archivo.getOriginalFilename());
        File destino = new File(STATIC_IMG_DIR + nombreArchivo);
        archivo.transferTo(destino);

        return "img/" + nombreArchivo;
    }
}
