package uk.ac.aber.cs394.olz1.model.interfaces;

/**
* Enum that stores different types of step that is utilized to differentiate between them in order to display correct
* messages and visualization of step corresponding to the action as well as is able to show which step of the algorithm
* needs to be carried out when user clicks next
 */
public enum TypeOfStep {
    START,
    VISIT,
    CHECK_EDGE,
    RELAX_EDGE,
    NO_UPDATE,
    FINISH
}
