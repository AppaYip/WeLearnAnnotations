package io.github.AppaYip.processor;

import com.google.auto.service.AutoService;
import io.github.AppaYip.annotations.MyAnnotation;

import javax.annotation.processing.*;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic;
import java.util.Set;

@AutoService(Processor.class)
@SupportedAnnotationTypes("io.github.AppaYip.annotations.MyAnnotation")
public final class MyAnnotationProcessor extends AbstractProcessor {

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        for (Element element : roundEnv.getElementsAnnotatedWith(MyAnnotation.class)) {

            processingEnv.getMessager().printMessage(
                    Diagnostic.Kind.NOTE,
                    "Found annotated element: " + element,
                    element
            );
        }
        return true;
    }

    @Override
    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latestSupported();
    }
}
