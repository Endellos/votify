<<<<<<< HEAD:src/main/java/com/example/votify/service/Impl/FlowServiceImpl.java
package com.example.votify.service.Impl;
=======
package com.example.votify.service.impl;

>>>>>>> origin/createProject:src/main/java/com/example/votify/service/impl/FlowServiceImpl.java
import com.example.votify.domain.project.Flow;
import com.example.votify.domain.project.Notes;
import com.example.votify.domain.project.Statement;
import com.example.votify.domain.project.Subtheme;
import com.example.votify.domain.question.Question;
import com.example.votify.persistance.FlowRepository;
import com.example.votify.persistance.QuestionRepository;
import com.example.votify.persistance.StatementRepository;
import com.example.votify.presentation.dtos.flowDTOs.FlowResponseDTO;
import com.example.votify.service.contracts.FlowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FlowServiceImpl implements FlowService {

    private final FlowRepository flowRepository;
    private final StatementRepository statementRepository;
    private final QuestionRepository questionRepository;

    @Autowired
    public FlowServiceImpl(FlowRepository repository, StatementRepository statementRepository, QuestionRepository questionRepository) {
        this.flowRepository = repository;
        this.statementRepository = statementRepository;
        this.questionRepository = questionRepository;
    }

    @Override
    public Flow createNewFlow(FlowResponseDTO flowResponseDTO) {
        final Flow flow = new Flow();
        flow.setFlowType(flowResponseDTO.getFlowType());
        flowRepository.save(flow);
        return flow;
    }


    @Override
    public boolean pauseOrResumeFlow(Long id, boolean isActive) {
        Flow fLow = flowRepository.getFlowById(id).orElse(null);
        if (fLow == null) {
            return false;
        }
        fLow.setActive(isActive);
        flowRepository.save(fLow);
        return true;
    }


    @Override
    public Flow getFlowById(Long id) {
        return flowRepository.getFlowById(id).orElse(null);
    }



    @Override
    public List<Flow> getAllFlows() {
        return flowRepository.findAll();
    }


    @Override
    public Statement addNewStatement(Long id, String statement, String staticVisual, String dynamicVisual) {
        Flow flow = flowRepository.getFlowById(id).orElse(null);
        if (flow == null) {
            return null;
        }

        Statement s = new Statement();
        s.setStatement(statement);
        s.setDynamicVisual(dynamicVisual);
        s.setStaticVisual(staticVisual);

        flow.setStatement(s);

        flowRepository.save(flow);
        return statementRepository.save(s);

    }

    @Override
    public Flow addNoteToTheFlow(Flow flow, Notes notes) {
        List<Notes> notesList = flow.getNotes();
        notesList.add(notes);
        flow.setNotes(notesList);
        flowRepository.save(flow);
        return flow;
    }


    @Override
    public Flow addStatementToTheFlow(Long flowId, Statement statement) {
        Flow flow = flowRepository.getFlowById(flowId).orElse(null);
        flow.setStatement(statement);
        flowRepository.save(flow);
        return flow;
    }


    @Override
    public Flow addQuestionToTheFlow(Long flowId, Question questionList) {
        Flow flow = flowRepository.getFlowById(flowId).orElse(null);
        List<Question> questions = flow.getQuestionList();
        questions.add(questionList);
        flow.setQuestionList(questions);
        flowRepository.save(flow);
        return flow;
    }


    @Override
    public void deleteFlow(Long id) {
        flowRepository.deleteById(id);
    }

    @Override
    public Flow addSubthemeToTheFlow(Long flowId, Subtheme subTheme) {
        Flow flow = flowRepository.getFlowById(flowId).orElse(null);
        flow.setSubtheme(subTheme);
        flowRepository.save(flow);
        return flow;

    }
}