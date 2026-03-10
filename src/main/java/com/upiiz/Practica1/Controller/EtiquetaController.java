package com.upiiz.Practica1.Controller;

import org.springframework.stereotype.Controller;
import com.upiiz.Practica1.Models.EtiquetaHTML;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;


@Controller
public class EtiquetaController {
    private List<EtiquetaHTML> etiquetas;
    public EtiquetaController(){
        etiquetas = new ArrayList<>();
        // Categoría: Estructura
        etiquetas.add(new EtiquetaHTML("html", "Estructura", "Define la raíz de un documento HTML.", "&lt;html&gt;...&lt;/html&gt;", "lang", "&lt;!DOCTYPE html&gt;\n&lt;html lang=\"es\"&gt;\n  &lt;!-- Contenido --&gt;\n&lt;/html&gt;", "<!-- Elemento raíz (no visualizable dentro de otro body) -->"));
        etiquetas.add(new EtiquetaHTML("head", "Estructura", "Contiene metadatos del documento.", "&lt;head&gt;...&lt;/head&gt;", "profile", "&lt;head&gt;\n  &lt;title&gt;Mi Página&lt;/title&gt;\n  &lt;meta charset=\"UTF-8\"&gt;\n&lt;/head&gt;", "<!-- Metadatos (no visibles) -->"));
        etiquetas.add(new EtiquetaHTML("body", "Estructura", "Contiene el contenido visible del documento.", "&lt;body&gt;...&lt;/body&gt;", "global attributes", "&lt;body&gt;\n  &lt;h1&gt;Hola Mundo&lt;/h1&gt;\n  &lt;p&gt;Contenido...&lt;/p&gt;\n&lt;/body&gt;", "<h1>Hola Mundo</h1><p>Contenido...</p>"));

        // Categoría: Semánticas
        etiquetas.add(new EtiquetaHTML("header", "Semánticas", "Define la cabecera de una página o sección.", "&lt;header&gt;...&lt;/header&gt;", "global attributes", "&lt;header&gt;\n  &lt;h1&gt;Mi Sitio Web&lt;/h1&gt;\n  &lt;nav&gt;...&lt;/nav&gt;\n&lt;/header&gt;", "<header style='background:#f4f4f4; padding:10px; border-bottom:1px solid #ddd;'><h1>Mi Sitio Web</h1></header>"));
        etiquetas.add(new EtiquetaHTML("footer", "Semánticas", "Define el pie de página de una página o sección.", "&lt;footer&gt;...&lt;/footer&gt;", "global attributes", "&lt;footer&gt;\n  &lt;p&gt;&copy; 2024 Mi Empresa&lt;/p&gt;\n&lt;/footer&gt;", "<footer style='background:#333; color:white; padding:10px; text-align:center;'><p>&copy; 2024 Mi Empresa</p></footer>"));
        etiquetas.add(new EtiquetaHTML("section", "Semánticas", "Define una sección genérica en el documento.", "&lt;section&gt;...&lt;/section&gt;", "global attributes", "&lt;section&gt;\n  &lt;h2&gt;Sobre Nosotros&lt;/h2&gt;\n  &lt;p&gt;Información de la empresa...&lt;/p&gt;\n&lt;/section&gt;", "<section style='border:1px solid #ccc; padding:15px; margin:10px 0;'><h2>Sobre Nosotros</h2><p>Información de la empresa...</p></section>"));
        etiquetas.add(new EtiquetaHTML("article", "Semánticas", "Define contenido independiente y autónomo.", "&lt;article&gt;...&lt;/article&gt;", "global attributes", "&lt;article&gt;\n  &lt;h2&gt;Título del Artículo&lt;/h2&gt;\n  &lt;p&gt;Contenido del artículo...&lt;/p&gt;\n&lt;/article&gt;", "<article style='border:1px solid #ddd; padding:15px; background:#fff;'><h2>Título del Artículo</h2><p>Contenido del artículo...</p></article>"));
        etiquetas.add(new EtiquetaHTML("nav", "Semánticas", "Define un conjunto de enlaces de navegación.", "&lt;nav&gt;...&lt;/nav&gt;", "global attributes", "&lt;nav&gt;\n  &lt;a href=\"#\"&gt;Inicio&lt;/a&gt; |\n  &lt;a href=\"#\"&gt;Servicios&lt;/a&gt; |\n  &lt;a href=\"#\"&gt;Contacto&lt;/a&gt;\n&lt;/nav&gt;", "<nav style='background:#eee; padding:10px;'><a href='#'>Inicio</a> | <a href='#'>Servicios</a> | <a href='#'>Contacto</a></nav>"));

        // Categoría: Texto
        etiquetas.add(new EtiquetaHTML("p", "Texto", "Define un párrafo.", "&lt;p&gt;...&lt;/p&gt;", "global attributes", "&lt;p&gt;\n  Este es un párrafo de texto.\n&lt;/p&gt;", "<p>Este es un párrafo de texto.</p>"));
        etiquetas.add(new EtiquetaHTML("h1", "Texto", "Define el encabezado más importante.", "&lt;h1&gt;...&lt;/h1&gt;", "global attributes", "&lt;h1&gt;Encabezado Nivel 1&lt;/h1&gt;", "<h1>Encabezado Nivel 1</h1>"));
        etiquetas.add(new EtiquetaHTML("h2", "Texto", "Define un encabezado de nivel 2.", "&lt;h2&gt;...&lt;/h2&gt;", "global attributes", "&lt;h2&gt;Encabezado Nivel 2&lt;/h2&gt;", "<h2>Encabezado Nivel 2</h2>"));
        etiquetas.add(new EtiquetaHTML("h3", "Texto", "Define un encabezado de nivel 3.", "&lt;h3&gt;...&lt;/h3&gt;", "global attributes", "&lt;h3&gt;Encabezado Nivel 3&lt;/h3&gt;", "<h3>Encabezado Nivel 3</h3>"));
        etiquetas.add(new EtiquetaHTML("h4", "Texto", "Define un encabezado de nivel 4.", "&lt;h4&gt;...&lt;/h4&gt;", "global attributes", "&lt;h4&gt;Encabezado Nivel 4&lt;/h4&gt;", "<h4>Encabezado Nivel 4</h4>"));
        etiquetas.add(new EtiquetaHTML("h5", "Texto", "Define un encabezado de nivel 5.", "&lt;h5&gt;...&lt;/h5&gt;", "global attributes", "&lt;h5&gt;Encabezado Nivel 5&lt;/h5&gt;", "<h5>Encabezado Nivel 5</h5>"));
        etiquetas.add(new EtiquetaHTML("h6", "Texto", "Define un encabezado de nivel 6.", "&lt;h6&gt;...&lt;/h6&gt;", "global attributes", "&lt;h6&gt;Encabezado Nivel 6&lt;/h6&gt;", "<h6>Encabezado Nivel 6</h6>"));
        etiquetas.add(new EtiquetaHTML("span", "Texto", "Contenedor en línea genérico para texto.", "&lt;span&gt;...&lt;/span&gt;", "global attributes", "&lt;p&gt;\n  Texto normal y &lt;span style=\"color:red; font-weight:bold;\"&gt;texto destacado&lt;/span&gt;.\n&lt;/p&gt;", "<p>Texto normal y <span style='color:red; font-weight:bold;'>texto destacado</span>.</p>"));
        etiquetas.add(new EtiquetaHTML("strong", "Texto", "Define texto con gran importancia (negrita).", "&lt;strong&gt;...&lt;/strong&gt;", "global attributes", "&lt;p&gt;\n  Esto es &lt;strong&gt;muy importante&lt;/strong&gt;.\n&lt;/p&gt;", "<p>Esto es <strong>muy importante</strong>.</p>"));
        etiquetas.add(new EtiquetaHTML("em", "Texto", "Define texto enfatizado (cursiva).", "&lt;em&gt;...&lt;/em&gt;", "global attributes", "&lt;p&gt;\n  Debemos &lt;em&gt;hacer énfasis&lt;/em&gt; en esto.\n&lt;/p&gt;", "<p>Debemos <em>hacer énfasis</em> en esto.</p>"));
        etiquetas.add(new EtiquetaHTML("b", "Texto", "Define texto en negrita sin importancia semántica extra.", "&lt;b&gt;...&lt;/b&gt;", "global attributes", "&lt;p&gt;\n  Texto en &lt;b&gt;negrita&lt;/b&gt; simple.\n&lt;/p&gt;", "<p>Texto en <b>negrita</b> simple.</p>"));
        etiquetas.add(new EtiquetaHTML("i", "Texto", "Define texto en cursiva (término técnico, etc.).", "&lt;i&gt;...&lt;/i&gt;", "global attributes", "&lt;p&gt;\n  El término &lt;i&gt;taxonomía&lt;/i&gt; es interesante.\n&lt;/p&gt;", "<p>El término <i>taxonomía</i> es interesante.</p>"));
        etiquetas.add(new EtiquetaHTML("mark", "Texto", "Define texto resaltado o marcado.", "&lt;mark&gt;...&lt;/mark&gt;", "global attributes", "&lt;p&gt;\n  No olvides &lt;mark&gt;comprar leche&lt;/mark&gt; hoy.\n&lt;/p&gt;", "<p>No olvides <mark>comprar leche</mark> hoy.</p>"));
        etiquetas.add(new EtiquetaHTML("small", "Texto", "Define texto pequeño (comentarios, derechos de autor).", "&lt;small&gt;...&lt;/small&gt;", "global attributes", "&lt;p&gt;\n  Precio: $100 &lt;small&gt;(más impuestos)&lt;/small&gt;\n&lt;/p&gt;", "<p>Precio: $100 <small>(más impuestos)</small></p>"));
        etiquetas.add(new EtiquetaHTML("del", "Texto", "Define texto que ha sido eliminado.", "&lt;del&gt;...&lt;/del&gt;", "cite, datetime", "&lt;p&gt;\n  Precio anterior: &lt;del&gt;$500&lt;/del&gt;\n&lt;/p&gt;", "<p>Precio anterior: <del>$500</del></p>"));
        etiquetas.add(new EtiquetaHTML("ins", "Texto", "Define texto que ha sido insertado.", "&lt;ins&gt;...&lt;/ins&gt;", "cite, datetime", "&lt;p&gt;\n  Precio nuevo: &lt;ins&gt;$450&lt;/ins&gt;\n&lt;/p&gt;", "<p>Precio nuevo: <ins>$450</ins></p>"));
        etiquetas.add(new EtiquetaHTML("sub", "Texto", "Define texto subíndice.", "&lt;sub&gt;...&lt;/sub&gt;", "global attributes", "&lt;p&gt;\n  Fórmula del agua: H&lt;sub&gt;2&lt;/sub&gt;O\n&lt;/p&gt;", "<p>Fórmula del agua: H<sub>2</sub>O</p>"));
        etiquetas.add(new EtiquetaHTML("sup", "Texto", "Define texto superíndice.", "&lt;sup&gt;...&lt;/sup&gt;", "global attributes", "&lt;p&gt;\n  Ecuación: E = mc&lt;sup&gt;2&lt;/sup&gt;\n&lt;/p&gt;", "<p>Ecuación: E = mc<sup>2</sup></p>"));

        // Categoría: Enlaces e Imágenes
        etiquetas.add(new EtiquetaHTML("a", "Enlaces e Imágenes", "Define un hipervínculo.", "&lt;a href=\"...\"&gt;...&lt;/a&gt;", "href, target, download", "&lt;p&gt;\n  Visita &lt;a href=\"https://www.google.com\" target=\"_blank\"&gt;Google&lt;/a&gt;\n&lt;/p&gt;", "<p>Visita <a href='https://www.google.com' target='_blank'>Google</a></p>"));
        etiquetas.add(new EtiquetaHTML("img", "Enlaces e Imágenes", "Define una imagen.", "&lt;img src=\"...\" alt=\"...\"&gt;", "src, alt, width, height", "&lt;img src=\"https://www.w3schools.com/html/pic_trulli.jpg\" \n     alt=\"Casa Italiana\" \n     width=\"200\"&gt;", "<img src='https://www.w3schools.com/html/pic_trulli.jpg' alt='Casa Italiana' width='200'>"));
        etiquetas.add(new EtiquetaHTML("picture", "Enlaces e Imágenes", "Define un contenedor para múltiples recursos de imagen.", "&lt;picture&gt;...&lt;/picture&gt;", "global attributes", "&lt;picture&gt;\n  &lt;source media=\"(min-width: 650px)\" srcset=\"https://www.w3schools.com/html/img_food.jpg\"&gt;\n  &lt;source media=\"(min-width: 465px)\" srcset=\"https://www.w3schools.com/html/img_car.jpg\"&gt;\n  &lt;img src=\"https://www.w3schools.com/html/img_girl.jpg\" style=\"width:auto;\"&gt;\n&lt;/picture&gt;", "<picture><source media='(min-width: 650px)' srcset='https://www.w3schools.com/html/img_food.jpg'><source media='(min-width: 465px)' srcset='https://www.w3schools.com/html/img_car.jpg'><img src='https://www.w3schools.com/html/img_girl.jpg' style='width:200px;'></picture>"));

        // Categoría: Listas
        etiquetas.add(new EtiquetaHTML("ul", "Listas", "Define una lista desordenada.", "&lt;ul&gt;...&lt;/ul&gt;", "global attributes", "&lt;ul&gt;\n  &lt;li&gt;Café&lt;/li&gt;\n  &lt;li&gt;Té&lt;/li&gt;\n  &lt;li&gt;Leche&lt;/li&gt;\n&lt;/ul&gt;", "<ul><li>Café</li><li>Té</li><li>Leche</li></ul>"));
        etiquetas.add(new EtiquetaHTML("ol", "Listas", "Define una lista ordenada.", "&lt;ol&gt;...&lt;/ol&gt;", "start, type, reversed", "&lt;ol&gt;\n  &lt;li&gt;Primer paso&lt;/li&gt;\n  &lt;li&gt;Segundo paso&lt;/li&gt;\n  &lt;li&gt;Tercer paso&lt;/li&gt;\n&lt;/ol&gt;", "<ol><li>Primer paso</li><li>Segundo paso</li><li>Tercer paso</li></ol>"));
        etiquetas.add(new EtiquetaHTML("li", "Listas", "Define un elemento de lista.", "&lt;li&gt;...&lt;/li&gt;", "value", "&lt;ul&gt;\n  &lt;li&gt;Elemento 1&lt;/li&gt;\n  &lt;li&gt;Elemento 2&lt;/li&gt;\n&lt;/ul&gt;", "<ul><li>Elemento 1</li><li>Elemento 2</li></ul>"));
        etiquetas.add(new EtiquetaHTML("dl", "Listas", "Define una lista de descripción.", "&lt;dl&gt;...&lt;/dl&gt;", "global attributes", "&lt;dl&gt;\n  &lt;dt&gt;Café&lt;/dt&gt;\n  &lt;dd&gt;Bebida caliente negra&lt;/dd&gt;\n  &lt;dt&gt;Leche&lt;/dt&gt;\n  &lt;dd&gt;Bebida blanca fría&lt;/dd&gt;\n&lt;/dl&gt;", "<dl><dt>Café</dt><dd>Bebida caliente negra</dd><dt>Leche</dt><dd>Bebida blanca fría</dd></dl>"));
        etiquetas.add(new EtiquetaHTML("dt", "Listas", "Define un término en una lista de descripción.", "&lt;dt&gt;...&lt;/dt&gt;", "global attributes", "&lt;dl&gt;\n  &lt;dt&gt;HTML&lt;/dt&gt;\n  &lt;dd&gt;HyperText Markup Language&lt;/dd&gt;\n&lt;/dl&gt;", "<dl><dt>HTML</dt><dd>HyperText Markup Language</dd></dl>"));
        etiquetas.add(new EtiquetaHTML("dd", "Listas", "Define la descripción de un término.", "&lt;dd&gt;...&lt;/dd&gt;", "global attributes", "&lt;dl&gt;\n  &lt;dt&gt;CSS&lt;/dt&gt;\n  &lt;dd&gt;Cascading Style Sheets&lt;/dd&gt;\n&lt;/dl&gt;", "<dl><dt>CSS</dt><dd>Cascading Style Sheets</dd></dl>"));

        // Categoría: Tablas
        etiquetas.add(new EtiquetaHTML("table", "Tablas", "Define una tabla.", "&lt;table&gt;...&lt;/table&gt;", "global attributes", "&lt;table border=\"1\"&gt;\n  &lt;tr&gt;\n    &lt;th&gt;Nombre&lt;/th&gt;\n    &lt;th&gt;Edad&lt;/th&gt;\n  &lt;/tr&gt;\n  &lt;tr&gt;\n    &lt;td&gt;Juan&lt;/td&gt;\n    &lt;td&gt;25&lt;/td&gt;\n  &lt;/tr&gt;\n&lt;/table&gt;", "<table border='1'><tr><th>Nombre</th><th>Edad</th></tr><tr><td>Juan</td><td>25</td></tr></table>"));
        etiquetas.add(new EtiquetaHTML("tr", "Tablas", "Define una fila en una tabla.", "&lt;tr&gt;...&lt;/tr&gt;", "global attributes", "&lt;table border=\"1\"&gt;\n  &lt;tr&gt;\n    &lt;td&gt;Fila 1&lt;/td&gt;\n  &lt;/tr&gt;\n  &lt;tr&gt;\n    &lt;td&gt;Fila 2&lt;/td&gt;\n  &lt;/tr&gt;\n&lt;/table&gt;", "<table border='1'><tr><td>Fila 1</td></tr><tr><td>Fila 2</td></tr></table>"));
        etiquetas.add(new EtiquetaHTML("td", "Tablas", "Define una celda de datos en una tabla.", "&lt;td&gt;...&lt;/td&gt;", "colspan, rowspan", "&lt;table border=\"1\"&gt;\n  &lt;tr&gt;\n    &lt;td&gt;Celda A&lt;/td&gt;\n    &lt;td&gt;Celda B&lt;/td&gt;\n  &lt;/tr&gt;\n&lt;/table&gt;", "<table border='1'><tr><td>Celda A</td><td>Celda B</td></tr></table>"));
        etiquetas.add(new EtiquetaHTML("th", "Tablas", "Define una celda de encabezado en una tabla.", "&lt;th&gt;...&lt;/th&gt;", "scope, colspan, rowspan", "&lt;table border=\"1\"&gt;\n  &lt;tr&gt;\n    &lt;th&gt;Encabezado&lt;/th&gt;\n  &lt;/tr&gt;\n  &lt;tr&gt;\n    &lt;td&gt;Dato&lt;/td&gt;\n  &lt;/tr&gt;\n&lt;/table&gt;", "<table border='1'><tr><th>Encabezado</th></tr><tr><td>Dato</td></tr></table>"));
        etiquetas.add(new EtiquetaHTML("thead", "Tablas", "Agrupa el contenido del encabezado en una tabla.", "&lt;thead&gt;...&lt;/thead&gt;", "global attributes", "&lt;table border=\"1\"&gt;\n  &lt;thead&gt;\n    &lt;tr&gt;&lt;th&gt;Mes&lt;/th&gt;&lt;th&gt;Ahorro&lt;/th&gt;&lt;/tr&gt;\n  &lt;/thead&gt;\n  &lt;tbody&gt;\n    &lt;tr&gt;&lt;td&gt;Enero&lt;/td&gt;&lt;td&gt;$100&lt;/td&gt;&lt;/tr&gt;\n  &lt;/tbody&gt;\n&lt;/table&gt;", "<table border='1'><thead><tr><th>Mes</th><th>Ahorro</th></tr></thead><tbody><tr><td>Enero</td><td>$100</td></tr></tbody></table>"));
        etiquetas.add(new EtiquetaHTML("tbody", "Tablas", "Agrupa el contenido del cuerpo en una tabla.", "&lt;tbody&gt;...&lt;/tbody&gt;", "global attributes", "&lt;table border=\"1\"&gt;\n  &lt;thead&gt;\n    &lt;tr&gt;&lt;th&gt;Item&lt;/th&gt;&lt;/tr&gt;\n  &lt;/thead&gt;\n  &lt;tbody&gt;\n    &lt;tr&gt;&lt;td&gt;Teclado&lt;/td&gt;&lt;/tr&gt;\n    &lt;tr&gt;&lt;td&gt;Mouse&lt;/td&gt;&lt;/tr&gt;\n  &lt;/tbody&gt;\n&lt;/table&gt;", "<table border='1'><thead><tr><th>Item</th></tr></thead><tbody><tr><td>Teclado</td></tr><tr><td>Mouse</td></tr></tbody></table>"));
        etiquetas.add(new EtiquetaHTML("tfoot", "Tablas", "Agrupa el contenido del pie en una tabla.", "&lt;tfoot&gt;...&lt;/tfoot&gt;", "global attributes", "&lt;table border=\"1\"&gt;\n  &lt;tbody&gt;\n    &lt;tr&gt;&lt;td&gt;Producto 1&lt;/td&gt;&lt;td&gt;$10&lt;/td&gt;&lt;/tr&gt;\n  &lt;/tbody&gt;\n  &lt;tfoot&gt;\n    &lt;tr&gt;&lt;td&gt;Total&lt;/td&gt;&lt;td&gt;$10&lt;/td&gt;&lt;/tr&gt;\n  &lt;/tfoot&gt;\n&lt;/table&gt;", "<table border='1'><tbody><tr><td>Producto 1</td><td>$10</td></tr></tbody><tfoot><tr><td>Total</td><td>$10</td></tr></tfoot></table>"));
        etiquetas.add(new EtiquetaHTML("caption", "Tablas", "Define un título para la tabla.", "&lt;caption&gt;...&lt;/caption&gt;", "global attributes", "&lt;table border=\"1\"&gt;\n  &lt;caption&gt;Ahorros Mensuales&lt;/caption&gt;\n  &lt;tr&gt;&lt;td&gt;Enero&lt;/td&gt;&lt;td&gt;$100&lt;/td&gt;&lt;/tr&gt;\n&lt;/table&gt;", "<table border='1'><caption>Ahorros Mensuales</caption><tr><td>Enero</td><td>$100</td></tr></table>"));

        // Categoría: Formularios
        etiquetas.add(new EtiquetaHTML("form", "Formularios", "Define un formulario HTML.", "&lt;form&gt;...&lt;/form&gt;", "action, method, enctype", "&lt;form action=\"/submit\"&gt;\n  &lt;label&gt;Nombre:&lt;/label&gt;\n  &lt;input type=\"text\"&gt;\n  &lt;input type=\"submit\" value=\"Enviar\"&gt;\n&lt;/form&gt;", "<form action='#'><label>Nombre:</label> <input type='text'> <input type='submit' value='Enviar'></form>"));
        etiquetas.add(new EtiquetaHTML("input", "Formularios", "Define un control de entrada. Tipos: text, password, radio, checkbox, submit, etc.", "&lt;input type=\"...\"&gt;", "type, name, value", "&lt;form&gt;\n  &lt;input type=\"text\" placeholder=\"Usuario\"&gt;&lt;br&gt;\n  &lt;input type=\"password\" placeholder=\"Contraseña\"&gt;&lt;br&gt;\n  &lt;input type=\"checkbox\"&gt; Acepto&lt;br&gt;\n  &lt;input type=\"submit\" value=\"Login\"&gt;\n&lt;/form&gt;", "<form><input type='text' placeholder='Usuario'><br><input type='password' placeholder='Contraseña'><br><input type='checkbox'> Acepto<br><input type='submit' value='Login'></form>"));
        etiquetas.add(new EtiquetaHTML("label", "Formularios", "Define una etiqueta para un elemento &lt;input&gt;.", "&lt;label&gt;...&lt;/label&gt;", "for", "&lt;form&gt;\n  &lt;label for=\"email\"&gt;Correo:&lt;/label&gt;\n  &lt;input type=\"email\" id=\"email\"&gt;\n&lt;/form&gt;", "<form><label for='email'>Correo:</label> <input type='email' id='email'></form>"));
        etiquetas.add(new EtiquetaHTML("button", "Formularios", "Define un botón clicable.", "&lt;button&gt;...&lt;/button&gt;", "type, disabled", "&lt;button type=\"button\" onclick=\"alert('Hola')\"&gt;\n  Haz Clic Aquí\n&lt;/button&gt;", "<button type='button' onclick=\"alert('Hola')\">Haz Clic Aquí</button>"));
        etiquetas.add(new EtiquetaHTML("select", "Formularios", "Define una lista desplegable.", "&lt;select&gt;...&lt;/select&gt;", "name, multiple", "&lt;select&gt;\n  &lt;option value=\"volvo\"&gt;Volvo&lt;/option&gt;\n  &lt;option value=\"saab\"&gt;Saab&lt;/option&gt;\n  &lt;option value=\"mercedes\"&gt;Mercedes&lt;/option&gt;\n&lt;/select&gt;", "<select><option value='volvo'>Volvo</option><option value='saab'>Saab</option><option value='mercedes'>Mercedes</option></select>"));

        // Categoría: Multimedia
        etiquetas.add(new EtiquetaHTML("audio", "Multimedia", "Define contenido de sonido.", "&lt;audio&gt;...&lt;/audio&gt;", "src, controls, autoplay, loop", "&lt;audio controls&gt;\n  &lt;source src=\"https://www.w3schools.com/html/horse.mp3\" type=\"audio/mpeg\"&gt;\n  Tu navegador no soporta audio.\n&lt;/audio&gt;", "<audio controls><source src='https://www.w3schools.com/html/horse.mp3' type='audio/mpeg'>Tu navegador no soporta audio.</audio>"));
        etiquetas.add(new EtiquetaHTML("video", "Multimedia", "Define contenido de video.", "&lt;video&gt;...&lt;/video&gt;", "src, controls, width, height", "&lt;video width=\"320\" height=\"240\" controls&gt;\n  &lt;source src=\"https://www.w3schools.com/html/mov_bbb.mp4\" type=\"video/mp4\"&gt;\n  Tu navegador no soporta video.\n&lt;/video&gt;", "<video width='320' height='240' controls><source src='https://www.w3schools.com/html/mov_bbb.mp4' type='video/mp4'>Tu navegador no soporta video.</video>"));
        etiquetas.add(new EtiquetaHTML("source", "Multimedia", "Define múltiples recursos multimedia para video y audio.", "&lt;source src=\"...\" type=\"...\"&gt;", "src, type, media", "&lt;audio controls&gt;\n  &lt;source src=\"horse.ogg\" type=\"audio/ogg\"&gt;\n  &lt;source src=\"horse.mp3\" type=\"audio/mpeg\"&gt;\n&lt;/audio&gt;", "<audio controls><source src='https://www.w3schools.com/html/horse.mp3' type='audio/mpeg'></audio>"));
    }

    
    @GetMapping("/")
    public String inicio(Model model){
        model.addAttribute("etiquetas", etiquetas);
        return "index";
        //llama a index.html y le pasa la lista de etiquetas para mostrarla en la vista
    }
    //ruta dinamica
    @GetMapping("/etiqueta/{nombre}")
    public String detalleEtiqueta(@PathVariable String nombre, Model model){
        EtiquetaHTML etiquetaActual = null;
        int indexActual = -1;
        //realizamos busqueda
        for(int i = 0; i < etiquetas.size(); i++){
            if(etiquetas.get(i).getNombre().equalsIgnoreCase(nombre)){
                etiquetaActual = etiquetas.get(i);
                indexActual = i;
                break;
            }
        }
        if(etiquetaActual == null){
            return "redirect:/"; //si no se encuentra la etiqueta, redirige al inicio
        }
        EtiquetaHTML anterior = (indexActual > 0) ? etiquetas.get(indexActual -1 ) : null;
        EtiquetaHTML siguiente = (indexActual < etiquetas.size() -1) ? etiquetas.get(indexActual +1): null;

        model.addAttribute("etiqueta", etiquetaActual);
        model.addAttribute("anterior", anterior);
        model.addAttribute("siguiente", siguiente);
        return "detalleEtiqueta";
        //llama a detalleEtiqueta.html y le pasa la etiqueta actual, la anterior y la
    }

    
}
