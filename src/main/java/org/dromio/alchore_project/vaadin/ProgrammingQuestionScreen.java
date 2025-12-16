package org.dromio.alchore_project.vaadin;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.router.Route;
import de.f0rce.ace.AceEditor;
import de.f0rce.ace.enums.AceMode;
import de.f0rce.ace.enums.AceTheme;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Route("/programming/problem")
@SuppressWarnings("unused")
public class ProgrammingQuestionScreen extends Div {

    private static final Logger log = LoggerFactory.getLogger(ProgrammingQuestionScreen.class);

    private final Resource sampleQuestion = new FileSystemResource("/home/snoopy/code/alchore_project/mockups/testQuestion.md");
    private static final String EDITOR_CLASS_NAME = "alchore-code-editor";
    private static final String EDITOR_LAYOUT_CLASS_NAME = "alchore-code-layout";
    private static final String APP_NAME_CLASS_NAME = "alchore-app-name-div";
    private static final String MARKDOWN_PREVIEW_CLASS_NAME = "alchore-markdown-preview";
    private static final String MARKDOWN_PREVIEW_HEADER_CLASS_NAME = "alchore-markdown-header-preview";
    private static final String MARKDOWN_PREVIEW_CONTAINER_CLASS_NAME = "alchore-preview-container";
    private static final String PROGRAMMING_SCREEN_CLASS_NAME = "alchore-programming-screen";
    private static final String HEADER_LAYOUT_CLASS_NAME = "alchore-header-layout";

    private final AceEditor aceEditor = new AceEditor();

    public ProgrammingQuestionScreen() {
        buildUi();
    }

    private void buildUi() {
        addClassName(PROGRAMMING_SCREEN_CLASS_NAME);
        var headerLayout = buildHeader();
        var editor = buildEditor();
        add(headerLayout, editor);
    }

    private HorizontalLayout buildHeader() {
        var headerLayout = new HorizontalLayout();
        headerLayout.addClassName(HEADER_LAYOUT_CLASS_NAME);

        var languageSelector = new Select<AceMode>();
        languageSelector.setItems(AceMode.java, AceMode.c_cpp);
        languageSelector.setValue(AceMode.java);
        languageSelector.setTextRenderer( m -> {
            switch (m) {
                case java -> {
                    return "Java";
                }
                case c_cpp -> {
                    return "C ++";
                }
                default -> {
                    return "Non-selected";
                }
            }
        });
        languageSelector.setEmptySelectionAllowed(false);
        languageSelector.addValueChangeListener( e -> aceEditor.setMode(e.getValue()));

        headerLayout.add(languageSelector);

        return headerLayout;
    }


    private SplitLayout buildEditor() {

        aceEditor.setTheme(AceTheme.chrome);
        aceEditor.setMode(AceMode.java);
        aceEditor.addClassName(EDITOR_CLASS_NAME);

        var loadedSampleQuestion = "# Sample";
        try {
            loadedSampleQuestion = sampleQuestion.getContentAsString(StandardCharsets.UTF_8);
        }
        catch (IOException ex) {
            log.error("Could not load sample markdown question from file system, error is {}", ex.getMessage());
        }

        var editorLayout = new SplitLayout(aceEditor, getPreviewView("description".toUpperCase(), loadedSampleQuestion));
        editorLayout.addClassName(EDITOR_LAYOUT_CLASS_NAME);
        editorLayout.setSplitterPosition(50);

        return editorLayout;
    }

    private VerticalLayout getPreviewView(String previewFor, String previewContent) {

        var previewContentLayout = new VerticalLayout();
        previewContentLayout.addClassName(MARKDOWN_PREVIEW_CONTAINER_CLASS_NAME);

        var previewHeader = new Div();
        previewHeader.setText(previewFor);
        previewHeader.addClassName(MARKDOWN_PREVIEW_HEADER_CLASS_NAME);

        var questionMarkdownPreview = new Markdown();
        questionMarkdownPreview.setContent(previewContent);
        questionMarkdownPreview.addClassName(MARKDOWN_PREVIEW_CLASS_NAME);

        previewContentLayout.add(previewHeader, questionMarkdownPreview);
        return previewContentLayout;
    }

}
