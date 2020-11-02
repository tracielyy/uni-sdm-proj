/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import javafx.event.EventHandler;
import javafx.scene.control.TableCell;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;

/**
 *
 * @author shiji
 */
public class EditingCell extends TableCell<BugReport, String>
{
    private TextField textfield;
    
    public EditingCell()
    {
        
    }
    
    @Override
    public void startEdit()
    {
        if (!isEmpty())
        {
            super.startEdit();
            createTextField();
            setText(null);
            setGraphic(textfield);
            textfield.selectAll();
        }
    }
    
    @Override
    public void cancelEdit()
    {
        super.cancelEdit();
        setText((String) getItem());
        setGraphic(null);
    }
    
    @Override
    public void updateItem(String item, boolean empty)
    {
        super.updateItem(item, empty);
        
        if(empty)
        {
            setText(null);
            setGraphic(null);
        }
        else
        {
            if(isEditing())
            {
                if(textfield != null)
                    textfield.setText(getString());
                setText(null);
                setGraphic(textfield);
            }
            else
            {
                setText(getString());
                setGraphic(null);
            }
        }
    }
    
    private void createTextField()
    {
        textfield = new TextField(getString());
        textfield.setMinWidth(this.getWidth() - this.getGraphicTextGap() * 2);
        textfield.setOnKeyPressed (new EventHandler<KeyEvent>(){
            @Override
            public void handle(KeyEvent t)
            {
                if (t.getCode() == KeyCode.ENTER)
                    commitEdit(textfield.getText());
                else if (t.getCode() == KeyCode.ESCAPE)
                    cancelEdit();
            }
        });
        textfield.focusedProperty().addListener(new ChangeListener<Boolean>(){
           @Override
           public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue)
           {
               if (!newValue && textfield != null)
                   commitEdit(textfield.getText());
           }
        });        
    }
    
    private String getString()
    {
        return getItem() == null ?  "" : getItem().toString();
    }
}
