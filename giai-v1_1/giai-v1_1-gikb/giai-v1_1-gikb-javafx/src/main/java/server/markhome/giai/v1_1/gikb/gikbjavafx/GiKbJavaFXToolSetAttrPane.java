// Description: Java 25 JavaFX Attribute Pane implementation for ToolSet.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbjavafx;

import java.math.*;
import java.time.*;
import java.text.*;
import java.util.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.Priority;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.Inz;
import server.markhome.cf.javafx.*;
import server.markhome.cf.javafx.CFReferenceEditor.ICFReferenceCallback;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/**
 *	GiKbJavaFXToolSetAttrPane JavaFX Attribute Pane implementation
 *	for ToolSet.
 */
public class GiKbJavaFXToolSetAttrPane
extends CFGridPane
implements IGiKbJavaFXToolSetPaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	boolean javafxIsInitializing = true;

	protected class Tool0CFLabel
		extends CFLabel
	{
		public Tool0CFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.LookupTool0.EffLabel"));
		}
	}

	protected class CallbackTool0Chosen
	implements IGiKbJavaFXToolChosen
	{
		public CallbackTool0Chosen() {
		}

		public void choseTool( IGiKbToolObj value ) {
			if( javafxReferenceLookupTool0 != null ) {
				IGiKbToolSetObj cur = getJavaFXFocusAsToolSet();
				if( cur != null ) {
					IGiKbToolSetEditObj editObj = (IGiKbToolSetEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupTool0.setReferencedObject( value );
							editObj.setRequiredLookupTool0( value );
						}
					}
				}
			}
		}
	}

	protected class Tool0ReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool0.getReferencedObject();
			java.util.List<IGiKbToolObj> listOfTool = null;
			listOfTool = schemaObj.getToolTableObj().readAllTool();
			if( listOfTool == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfTool" );
			}
			Collection<IGiKbToolObj> cltn = listOfTool;
			CFBorderPane form = javafxSchema.getToolFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackTool0Chosen() );
			((IGiKbJavaFXToolPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool0.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbTool.CLASS_CODE ) {
						form = javafxSchema.getToolFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXToolPaneCommon spec = (IGiKbJavaFXToolPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbToolObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class Tool0CFReferenceEditor
		extends CFReferenceEditor
	{
		public Tool0CFReferenceEditor() {
			super( new Tool0ReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Tool0.EffLabel" );
		}
	}

	protected class Tool1CFLabel
		extends CFLabel
	{
		public Tool1CFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.LookupTool1.EffLabel"));
		}
	}

	protected class CallbackTool1Chosen
	implements IGiKbJavaFXToolChosen
	{
		public CallbackTool1Chosen() {
		}

		public void choseTool( IGiKbToolObj value ) {
			if( javafxReferenceLookupTool1 != null ) {
				IGiKbToolSetObj cur = getJavaFXFocusAsToolSet();
				if( cur != null ) {
					IGiKbToolSetEditObj editObj = (IGiKbToolSetEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupTool1.setReferencedObject( value );
							editObj.setOptionalLookupTool1( value );
						}
					}
				}
			}
		}
	}

	protected class Tool1ReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool1.getReferencedObject();
			java.util.List<IGiKbToolObj> listOfTool = null;
			listOfTool = schemaObj.getToolTableObj().readAllTool();
			if( listOfTool == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfTool" );
			}
			Collection<IGiKbToolObj> cltn = listOfTool;
			CFBorderPane form = javafxSchema.getToolFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackTool1Chosen() );
			((IGiKbJavaFXToolPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool1.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbTool.CLASS_CODE ) {
						form = javafxSchema.getToolFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXToolPaneCommon spec = (IGiKbJavaFXToolPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbToolObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class Tool1CFReferenceEditor
		extends CFReferenceEditor
	{
		public Tool1CFReferenceEditor() {
			super( new Tool1ReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Tool1.EffLabel" );
		}
	}

	protected class Tool2CFLabel
		extends CFLabel
	{
		public Tool2CFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.LookupTool2.EffLabel"));
		}
	}

	protected class CallbackTool2Chosen
	implements IGiKbJavaFXToolChosen
	{
		public CallbackTool2Chosen() {
		}

		public void choseTool( IGiKbToolObj value ) {
			if( javafxReferenceLookupTool2 != null ) {
				IGiKbToolSetObj cur = getJavaFXFocusAsToolSet();
				if( cur != null ) {
					IGiKbToolSetEditObj editObj = (IGiKbToolSetEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupTool2.setReferencedObject( value );
							editObj.setOptionalLookupTool2( value );
						}
					}
				}
			}
		}
	}

	protected class Tool2ReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool2.getReferencedObject();
			java.util.List<IGiKbToolObj> listOfTool = null;
			listOfTool = schemaObj.getToolTableObj().readAllTool();
			if( listOfTool == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfTool" );
			}
			Collection<IGiKbToolObj> cltn = listOfTool;
			CFBorderPane form = javafxSchema.getToolFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackTool2Chosen() );
			((IGiKbJavaFXToolPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool2.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbTool.CLASS_CODE ) {
						form = javafxSchema.getToolFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXToolPaneCommon spec = (IGiKbJavaFXToolPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbToolObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class Tool2CFReferenceEditor
		extends CFReferenceEditor
	{
		public Tool2CFReferenceEditor() {
			super( new Tool2ReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Tool2.EffLabel" );
		}
	}

	protected class Tool3CFLabel
		extends CFLabel
	{
		public Tool3CFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.LookupTool3.EffLabel"));
		}
	}

	protected class CallbackTool3Chosen
	implements IGiKbJavaFXToolChosen
	{
		public CallbackTool3Chosen() {
		}

		public void choseTool( IGiKbToolObj value ) {
			if( javafxReferenceLookupTool3 != null ) {
				IGiKbToolSetObj cur = getJavaFXFocusAsToolSet();
				if( cur != null ) {
					IGiKbToolSetEditObj editObj = (IGiKbToolSetEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupTool3.setReferencedObject( value );
							editObj.setOptionalLookupTool3( value );
						}
					}
				}
			}
		}
	}

	protected class Tool3ReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool3.getReferencedObject();
			java.util.List<IGiKbToolObj> listOfTool = null;
			listOfTool = schemaObj.getToolTableObj().readAllTool();
			if( listOfTool == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfTool" );
			}
			Collection<IGiKbToolObj> cltn = listOfTool;
			CFBorderPane form = javafxSchema.getToolFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackTool3Chosen() );
			((IGiKbJavaFXToolPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool3.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbTool.CLASS_CODE ) {
						form = javafxSchema.getToolFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXToolPaneCommon spec = (IGiKbJavaFXToolPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbToolObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class Tool3CFReferenceEditor
		extends CFReferenceEditor
	{
		public Tool3CFReferenceEditor() {
			super( new Tool3ReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Tool3.EffLabel" );
		}
	}

	protected class Tool4CFLabel
		extends CFLabel
	{
		public Tool4CFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.LookupTool4.EffLabel"));
		}
	}

	protected class CallbackTool4Chosen
	implements IGiKbJavaFXToolChosen
	{
		public CallbackTool4Chosen() {
		}

		public void choseTool( IGiKbToolObj value ) {
			if( javafxReferenceLookupTool4 != null ) {
				IGiKbToolSetObj cur = getJavaFXFocusAsToolSet();
				if( cur != null ) {
					IGiKbToolSetEditObj editObj = (IGiKbToolSetEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupTool4.setReferencedObject( value );
							editObj.setOptionalLookupTool4( value );
						}
					}
				}
			}
		}
	}

	protected class Tool4ReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool4.getReferencedObject();
			java.util.List<IGiKbToolObj> listOfTool = null;
			listOfTool = schemaObj.getToolTableObj().readAllTool();
			if( listOfTool == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfTool" );
			}
			Collection<IGiKbToolObj> cltn = listOfTool;
			CFBorderPane form = javafxSchema.getToolFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackTool4Chosen() );
			((IGiKbJavaFXToolPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool4.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbTool.CLASS_CODE ) {
						form = javafxSchema.getToolFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXToolPaneCommon spec = (IGiKbJavaFXToolPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbToolObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class Tool4CFReferenceEditor
		extends CFReferenceEditor
	{
		public Tool4CFReferenceEditor() {
			super( new Tool4ReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Tool4.EffLabel" );
		}
	}

	protected class Tool5CFLabel
		extends CFLabel
	{
		public Tool5CFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.LookupTool5.EffLabel"));
		}
	}

	protected class CallbackTool5Chosen
	implements IGiKbJavaFXToolChosen
	{
		public CallbackTool5Chosen() {
		}

		public void choseTool( IGiKbToolObj value ) {
			if( javafxReferenceLookupTool5 != null ) {
				IGiKbToolSetObj cur = getJavaFXFocusAsToolSet();
				if( cur != null ) {
					IGiKbToolSetEditObj editObj = (IGiKbToolSetEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupTool5.setReferencedObject( value );
							editObj.setOptionalLookupTool5( value );
						}
					}
				}
			}
		}
	}

	protected class Tool5ReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool5.getReferencedObject();
			java.util.List<IGiKbToolObj> listOfTool = null;
			listOfTool = schemaObj.getToolTableObj().readAllTool();
			if( listOfTool == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfTool" );
			}
			Collection<IGiKbToolObj> cltn = listOfTool;
			CFBorderPane form = javafxSchema.getToolFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackTool5Chosen() );
			((IGiKbJavaFXToolPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool5.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbTool.CLASS_CODE ) {
						form = javafxSchema.getToolFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXToolPaneCommon spec = (IGiKbJavaFXToolPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbToolObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class Tool5CFReferenceEditor
		extends CFReferenceEditor
	{
		public Tool5CFReferenceEditor() {
			super( new Tool5ReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Tool5.EffLabel" );
		}
	}

	protected class Tool6CFLabel
		extends CFLabel
	{
		public Tool6CFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.LookupTool6.EffLabel"));
		}
	}

	protected class CallbackTool6Chosen
	implements IGiKbJavaFXToolChosen
	{
		public CallbackTool6Chosen() {
		}

		public void choseTool( IGiKbToolObj value ) {
			if( javafxReferenceLookupTool6 != null ) {
				IGiKbToolSetObj cur = getJavaFXFocusAsToolSet();
				if( cur != null ) {
					IGiKbToolSetEditObj editObj = (IGiKbToolSetEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupTool6.setReferencedObject( value );
							editObj.setOptionalLookupTool6( value );
						}
					}
				}
			}
		}
	}

	protected class Tool6ReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool6.getReferencedObject();
			java.util.List<IGiKbToolObj> listOfTool = null;
			listOfTool = schemaObj.getToolTableObj().readAllTool();
			if( listOfTool == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfTool" );
			}
			Collection<IGiKbToolObj> cltn = listOfTool;
			CFBorderPane form = javafxSchema.getToolFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackTool6Chosen() );
			((IGiKbJavaFXToolPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool6.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbTool.CLASS_CODE ) {
						form = javafxSchema.getToolFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXToolPaneCommon spec = (IGiKbJavaFXToolPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbToolObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class Tool6CFReferenceEditor
		extends CFReferenceEditor
	{
		public Tool6CFReferenceEditor() {
			super( new Tool6ReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Tool6.EffLabel" );
		}
	}

	protected class Tool7CFLabel
		extends CFLabel
	{
		public Tool7CFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.LookupTool7.EffLabel"));
		}
	}

	protected class CallbackTool7Chosen
	implements IGiKbJavaFXToolChosen
	{
		public CallbackTool7Chosen() {
		}

		public void choseTool( IGiKbToolObj value ) {
			if( javafxReferenceLookupTool7 != null ) {
				IGiKbToolSetObj cur = getJavaFXFocusAsToolSet();
				if( cur != null ) {
					IGiKbToolSetEditObj editObj = (IGiKbToolSetEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupTool7.setReferencedObject( value );
							editObj.setOptionalLookupTool7( value );
						}
					}
				}
			}
		}
	}

	protected class Tool7ReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool7.getReferencedObject();
			java.util.List<IGiKbToolObj> listOfTool = null;
			listOfTool = schemaObj.getToolTableObj().readAllTool();
			if( listOfTool == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfTool" );
			}
			Collection<IGiKbToolObj> cltn = listOfTool;
			CFBorderPane form = javafxSchema.getToolFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackTool7Chosen() );
			((IGiKbJavaFXToolPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbToolSetObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbToolObj referencedObj = (IGiKbToolObj)javafxReferenceLookupTool7.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbTool.CLASS_CODE ) {
						form = javafxSchema.getToolFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXToolPaneCommon spec = (IGiKbJavaFXToolPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbToolObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class Tool7CFReferenceEditor
		extends CFReferenceEditor
	{
		public Tool7CFReferenceEditor() {
			super( new Tool7ReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Tool7.EffLabel" );
		}
	}

	protected class IdCFLabel
		extends CFLabel
	{
		public IdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.Id.EffLabel"));
		}
	}

	protected class IdEditor
		extends CFInt16Editor
	{
		public IdEditor() {
			super();
			setMinValue( IGiKbToolSet.ID_MIN_VALUE );
			setMaxValue( IGiKbToolSet.ID_MAX_VALUE );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Id.EffLabel" );
		}
	}

	protected class NameCFLabel
		extends CFLabel
	{
		public NameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.Name.EffLabel"));
		}
	}

	protected class NameEditor
		extends CFStringEditor
	{
		public NameEditor() {
			super();
			setMaxLen( 511 );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Name.EffLabel" );
		}
	}

	protected class DescrCFLabel
		extends CFLabel
	{
		public DescrCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.Descr.EffLabel"));
		}
	}

	protected class DescrEditor
		extends CFStringEditor
	{
		public DescrEditor() {
			super();
			setMaxLen( 255 );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Descr.EffLabel" );
		}
	}

	protected class RevisionStringCFLabel
		extends CFLabel
	{
		public RevisionStringCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.RevisionString.EffLabel"));
		}
	}

	protected class RevisionStringEditor
		extends CFStringEditor
	{
		public RevisionStringEditor() {
			super();
			setMaxLen( 255 );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.RevisionString.EffLabel" );
		}
	}

	protected class IsSupportedCFLabel
		extends CFLabel
	{
		public IsSupportedCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.IsSupported.EffLabel"));
		}
	}

	protected class IsSupportedEditor
		extends CFBoolEditor
	{
		public IsSupportedEditor() {
			super();
			setIsNullable( false );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.IsSupported.EffLabel" );
		}
	}

	protected class GenerateCFLabel
		extends CFLabel
	{
		public GenerateCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.ToolSet.AttrPane.Generate.EffLabel"));
		}
	}

	protected class GenerateEditor
		extends CFBoolEditor
	{
		public GenerateEditor() {
			super();
			setIsNullable( false );
			setFieldNameInzTag( "gikb.javafx.ToolSet.AttrPane.Generate.EffLabel" );
		}
	}

	protected IGiKbToolObj javafxLookupTool0Obj = null;
	protected Tool0CFLabel javafxLabelLookupTool0 = null;
	protected Tool0CFReferenceEditor javafxReferenceLookupTool0 = null;
	protected IGiKbToolObj javafxLookupTool1Obj = null;
	protected Tool1CFLabel javafxLabelLookupTool1 = null;
	protected Tool1CFReferenceEditor javafxReferenceLookupTool1 = null;
	protected IGiKbToolObj javafxLookupTool2Obj = null;
	protected Tool2CFLabel javafxLabelLookupTool2 = null;
	protected Tool2CFReferenceEditor javafxReferenceLookupTool2 = null;
	protected IGiKbToolObj javafxLookupTool3Obj = null;
	protected Tool3CFLabel javafxLabelLookupTool3 = null;
	protected Tool3CFReferenceEditor javafxReferenceLookupTool3 = null;
	protected IGiKbToolObj javafxLookupTool4Obj = null;
	protected Tool4CFLabel javafxLabelLookupTool4 = null;
	protected Tool4CFReferenceEditor javafxReferenceLookupTool4 = null;
	protected IGiKbToolObj javafxLookupTool5Obj = null;
	protected Tool5CFLabel javafxLabelLookupTool5 = null;
	protected Tool5CFReferenceEditor javafxReferenceLookupTool5 = null;
	protected IGiKbToolObj javafxLookupTool6Obj = null;
	protected Tool6CFLabel javafxLabelLookupTool6 = null;
	protected Tool6CFReferenceEditor javafxReferenceLookupTool6 = null;
	protected IGiKbToolObj javafxLookupTool7Obj = null;
	protected Tool7CFLabel javafxLabelLookupTool7 = null;
	protected Tool7CFReferenceEditor javafxReferenceLookupTool7 = null;
	protected IdCFLabel javafxLabelId = null;
	protected IdEditor javafxEditorId = null;
	protected NameCFLabel javafxLabelName = null;
	protected NameEditor javafxEditorName = null;
	protected DescrCFLabel javafxLabelDescr = null;
	protected DescrEditor javafxEditorDescr = null;
	protected RevisionStringCFLabel javafxLabelRevisionString = null;
	protected RevisionStringEditor javafxEditorRevisionString = null;
	protected IsSupportedCFLabel javafxLabelIsSupported = null;
	protected IsSupportedEditor javafxEditorIsSupported = null;
	protected GenerateCFLabel javafxLabelGenerate = null;
	protected GenerateEditor javafxEditorGenerate = null;

	public GiKbJavaFXToolSetAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbToolSetObj argFocus ) {
		super();
		Control ctrl;
		CFLabel label;
		CFReferenceEditor reference;
		final String S_ProcName = "construct-schema-focus";
		if( formManager == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"formManager" );
		}
		cfFormManager = formManager;
		if( argSchema == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				2,
				"argSchema" );
		}
		// argFocus is optional; focus may be set later during execution as
		// conditions of the runtime change.
		javafxSchema = argSchema;
		setJavaFXFocusAsToolSet( argFocus );
		setPadding( new Insets(5) );
		setHgap( 5 );
		setVgap( 5 );
		setAlignment( Pos.CENTER );
		ColumnConstraints column1 = new ColumnConstraints();
		column1.setPercentWidth( 100 );
		getColumnConstraints().addAll( column1 );
		int gridRow = 0;
		label = getJavaFXLabelLookupTool0();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupTool0();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupTool1();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupTool1();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupTool2();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupTool2();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupTool3();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupTool3();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupTool4();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupTool4();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupTool5();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupTool5();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupTool6();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupTool6();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupTool7();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupTool7();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorName();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelDescr();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorDescr();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelRevisionString();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorRevisionString();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelIsSupported();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorIsSupported();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelGenerate();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorGenerate();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		populateFields();
		adjustComponentEnableStates();
		javafxIsInitializing = false;
	}

	public ICFFormManager getCFFormManager() {
		return( cfFormManager );
	}

	public void setCFFormManager( ICFFormManager value ) {
		final String S_ProcName = "setCFFormManager";
		if( value == null ) {
			throw IYCFNullArgumentException.getService().getInstance( getClass(),
				S_ProcName,
				1,
				"value" );
		}
		cfFormManager = value;
	}

	public IGiKbJavaFXSchema getJavaFXSchema() {
		return( javafxSchema );
	}

	public void setJavaFXFocus( ICFLibAnyObj value ) {
		final String S_ProcName = "setJavaFXFocus";
		if( ( value == null ) || ( value instanceof IGiKbToolSetObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbToolSetObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbToolSetObj getJavaFXFocusAsToolSet() {
		return( (IGiKbToolSetObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsToolSet( IGiKbToolSetObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbToolSetObj getEffJavaFXFocus() {
		IGiKbToolSetObj eff = (IGiKbToolSetObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbToolSetObj)eff.getEdit();
			}
		}
		return( eff );
	}

	public IGiKbToolObj getJavaFXLookupTool0Obj() {
		return( javafxLookupTool0Obj );
	}

	public void setJavaFXLookupTool0Obj( IGiKbToolObj value ) {
		javafxLookupTool0Obj = value;
	}

	public CFLabel getJavaFXLabelLookupTool0() {
		if( javafxLabelLookupTool0 == null ) {
			javafxLabelLookupTool0 = new Tool0CFLabel();
		}
		return( javafxLabelLookupTool0 );
	}

	public CFReferenceEditor getJavaFXReferenceLookupTool0() {
		if( javafxReferenceLookupTool0 == null ) {
			javafxReferenceLookupTool0 = new Tool0CFReferenceEditor();
		}
		return( javafxReferenceLookupTool0 );
	}

	public void setJavaFXReferenceLookupTool0( Tool0CFReferenceEditor value ) {
		javafxReferenceLookupTool0 = value;
	}

	public IGiKbToolObj getJavaFXLookupTool1Obj() {
		return( javafxLookupTool1Obj );
	}

	public void setJavaFXLookupTool1Obj( IGiKbToolObj value ) {
		javafxLookupTool1Obj = value;
	}

	public CFLabel getJavaFXLabelLookupTool1() {
		if( javafxLabelLookupTool1 == null ) {
			javafxLabelLookupTool1 = new Tool1CFLabel();
		}
		return( javafxLabelLookupTool1 );
	}

	public CFReferenceEditor getJavaFXReferenceLookupTool1() {
		if( javafxReferenceLookupTool1 == null ) {
			javafxReferenceLookupTool1 = new Tool1CFReferenceEditor();
		}
		return( javafxReferenceLookupTool1 );
	}

	public void setJavaFXReferenceLookupTool1( Tool1CFReferenceEditor value ) {
		javafxReferenceLookupTool1 = value;
	}

	public IGiKbToolObj getJavaFXLookupTool2Obj() {
		return( javafxLookupTool2Obj );
	}

	public void setJavaFXLookupTool2Obj( IGiKbToolObj value ) {
		javafxLookupTool2Obj = value;
	}

	public CFLabel getJavaFXLabelLookupTool2() {
		if( javafxLabelLookupTool2 == null ) {
			javafxLabelLookupTool2 = new Tool2CFLabel();
		}
		return( javafxLabelLookupTool2 );
	}

	public CFReferenceEditor getJavaFXReferenceLookupTool2() {
		if( javafxReferenceLookupTool2 == null ) {
			javafxReferenceLookupTool2 = new Tool2CFReferenceEditor();
		}
		return( javafxReferenceLookupTool2 );
	}

	public void setJavaFXReferenceLookupTool2( Tool2CFReferenceEditor value ) {
		javafxReferenceLookupTool2 = value;
	}

	public IGiKbToolObj getJavaFXLookupTool3Obj() {
		return( javafxLookupTool3Obj );
	}

	public void setJavaFXLookupTool3Obj( IGiKbToolObj value ) {
		javafxLookupTool3Obj = value;
	}

	public CFLabel getJavaFXLabelLookupTool3() {
		if( javafxLabelLookupTool3 == null ) {
			javafxLabelLookupTool3 = new Tool3CFLabel();
		}
		return( javafxLabelLookupTool3 );
	}

	public CFReferenceEditor getJavaFXReferenceLookupTool3() {
		if( javafxReferenceLookupTool3 == null ) {
			javafxReferenceLookupTool3 = new Tool3CFReferenceEditor();
		}
		return( javafxReferenceLookupTool3 );
	}

	public void setJavaFXReferenceLookupTool3( Tool3CFReferenceEditor value ) {
		javafxReferenceLookupTool3 = value;
	}

	public IGiKbToolObj getJavaFXLookupTool4Obj() {
		return( javafxLookupTool4Obj );
	}

	public void setJavaFXLookupTool4Obj( IGiKbToolObj value ) {
		javafxLookupTool4Obj = value;
	}

	public CFLabel getJavaFXLabelLookupTool4() {
		if( javafxLabelLookupTool4 == null ) {
			javafxLabelLookupTool4 = new Tool4CFLabel();
		}
		return( javafxLabelLookupTool4 );
	}

	public CFReferenceEditor getJavaFXReferenceLookupTool4() {
		if( javafxReferenceLookupTool4 == null ) {
			javafxReferenceLookupTool4 = new Tool4CFReferenceEditor();
		}
		return( javafxReferenceLookupTool4 );
	}

	public void setJavaFXReferenceLookupTool4( Tool4CFReferenceEditor value ) {
		javafxReferenceLookupTool4 = value;
	}

	public IGiKbToolObj getJavaFXLookupTool5Obj() {
		return( javafxLookupTool5Obj );
	}

	public void setJavaFXLookupTool5Obj( IGiKbToolObj value ) {
		javafxLookupTool5Obj = value;
	}

	public CFLabel getJavaFXLabelLookupTool5() {
		if( javafxLabelLookupTool5 == null ) {
			javafxLabelLookupTool5 = new Tool5CFLabel();
		}
		return( javafxLabelLookupTool5 );
	}

	public CFReferenceEditor getJavaFXReferenceLookupTool5() {
		if( javafxReferenceLookupTool5 == null ) {
			javafxReferenceLookupTool5 = new Tool5CFReferenceEditor();
		}
		return( javafxReferenceLookupTool5 );
	}

	public void setJavaFXReferenceLookupTool5( Tool5CFReferenceEditor value ) {
		javafxReferenceLookupTool5 = value;
	}

	public IGiKbToolObj getJavaFXLookupTool6Obj() {
		return( javafxLookupTool6Obj );
	}

	public void setJavaFXLookupTool6Obj( IGiKbToolObj value ) {
		javafxLookupTool6Obj = value;
	}

	public CFLabel getJavaFXLabelLookupTool6() {
		if( javafxLabelLookupTool6 == null ) {
			javafxLabelLookupTool6 = new Tool6CFLabel();
		}
		return( javafxLabelLookupTool6 );
	}

	public CFReferenceEditor getJavaFXReferenceLookupTool6() {
		if( javafxReferenceLookupTool6 == null ) {
			javafxReferenceLookupTool6 = new Tool6CFReferenceEditor();
		}
		return( javafxReferenceLookupTool6 );
	}

	public void setJavaFXReferenceLookupTool6( Tool6CFReferenceEditor value ) {
		javafxReferenceLookupTool6 = value;
	}

	public IGiKbToolObj getJavaFXLookupTool7Obj() {
		return( javafxLookupTool7Obj );
	}

	public void setJavaFXLookupTool7Obj( IGiKbToolObj value ) {
		javafxLookupTool7Obj = value;
	}

	public CFLabel getJavaFXLabelLookupTool7() {
		if( javafxLabelLookupTool7 == null ) {
			javafxLabelLookupTool7 = new Tool7CFLabel();
		}
		return( javafxLabelLookupTool7 );
	}

	public CFReferenceEditor getJavaFXReferenceLookupTool7() {
		if( javafxReferenceLookupTool7 == null ) {
			javafxReferenceLookupTool7 = new Tool7CFReferenceEditor();
		}
		return( javafxReferenceLookupTool7 );
	}

	public void setJavaFXReferenceLookupTool7( Tool7CFReferenceEditor value ) {
		javafxReferenceLookupTool7 = value;
	}

	public IdCFLabel getJavaFXLabelId() {
		if( javafxLabelId == null ) {
			javafxLabelId = new IdCFLabel();
		}
		return( javafxLabelId );
	}

	public void setJavaFXLabelId( IdCFLabel value ) {
		javafxLabelId = value;
	}

	public IdEditor getJavaFXEditorId() {
		if( javafxEditorId == null ) {
			javafxEditorId = new IdEditor();
		}
		return( javafxEditorId );
	}

	public void setJavaFXEditorId( IdEditor value ) {
		javafxEditorId = value;
	}

	public NameCFLabel getJavaFXLabelName() {
		if( javafxLabelName == null ) {
			javafxLabelName = new NameCFLabel();
		}
		return( javafxLabelName );
	}

	public void setJavaFXLabelName( NameCFLabel value ) {
		javafxLabelName = value;
	}

	public NameEditor getJavaFXEditorName() {
		if( javafxEditorName == null ) {
			javafxEditorName = new NameEditor();
		}
		return( javafxEditorName );
	}

	public void setJavaFXEditorName( NameEditor value ) {
		javafxEditorName = value;
	}

	public DescrCFLabel getJavaFXLabelDescr() {
		if( javafxLabelDescr == null ) {
			javafxLabelDescr = new DescrCFLabel();
		}
		return( javafxLabelDescr );
	}

	public void setJavaFXLabelDescr( DescrCFLabel value ) {
		javafxLabelDescr = value;
	}

	public DescrEditor getJavaFXEditorDescr() {
		if( javafxEditorDescr == null ) {
			javafxEditorDescr = new DescrEditor();
		}
		return( javafxEditorDescr );
	}

	public void setJavaFXEditorDescr( DescrEditor value ) {
		javafxEditorDescr = value;
	}

	public RevisionStringCFLabel getJavaFXLabelRevisionString() {
		if( javafxLabelRevisionString == null ) {
			javafxLabelRevisionString = new RevisionStringCFLabel();
		}
		return( javafxLabelRevisionString );
	}

	public void setJavaFXLabelRevisionString( RevisionStringCFLabel value ) {
		javafxLabelRevisionString = value;
	}

	public RevisionStringEditor getJavaFXEditorRevisionString() {
		if( javafxEditorRevisionString == null ) {
			javafxEditorRevisionString = new RevisionStringEditor();
		}
		return( javafxEditorRevisionString );
	}

	public void setJavaFXEditorRevisionString( RevisionStringEditor value ) {
		javafxEditorRevisionString = value;
	}

	public IsSupportedCFLabel getJavaFXLabelIsSupported() {
		if( javafxLabelIsSupported == null ) {
			javafxLabelIsSupported = new IsSupportedCFLabel();
		}
		return( javafxLabelIsSupported );
	}

	public void setJavaFXLabelIsSupported( IsSupportedCFLabel value ) {
		javafxLabelIsSupported = value;
	}

	public IsSupportedEditor getJavaFXEditorIsSupported() {
		if( javafxEditorIsSupported == null ) {
			javafxEditorIsSupported = new IsSupportedEditor();
		}
		return( javafxEditorIsSupported );
	}

	public void setJavaFXEditorIsSupported( IsSupportedEditor value ) {
		javafxEditorIsSupported = value;
	}

	public GenerateCFLabel getJavaFXLabelGenerate() {
		if( javafxLabelGenerate == null ) {
			javafxLabelGenerate = new GenerateCFLabel();
		}
		return( javafxLabelGenerate );
	}

	public void setJavaFXLabelGenerate( GenerateCFLabel value ) {
		javafxLabelGenerate = value;
	}

	public GenerateEditor getJavaFXEditorGenerate() {
		if( javafxEditorGenerate == null ) {
			javafxEditorGenerate = new GenerateEditor();
		}
		return( javafxEditorGenerate );
	}

	public void setJavaFXEditorGenerate( GenerateEditor value ) {
		javafxEditorGenerate = value;
	}

	public void populateFields()
	{
		IGiKbToolSetObj popObj = getEffJavaFXFocus();
		if( getPaneMode() == CFPane.PaneMode.Unknown ) {
			popObj = null;
		}
		if( popObj == null ) {
			javafxLookupTool0Obj = null;
		}
		else {
			javafxLookupTool0Obj = (IGiKbToolObj)popObj.getRequiredLookupTool0( javafxIsInitializing );
		}
		if( javafxReferenceLookupTool0 != null ) {
			javafxReferenceLookupTool0.setReferencedObject( javafxLookupTool0Obj );
		}

		if( popObj == null ) {
			javafxLookupTool1Obj = null;
		}
		else {
			javafxLookupTool1Obj = (IGiKbToolObj)popObj.getOptionalLookupTool1( javafxIsInitializing );
		}
		if( javafxReferenceLookupTool1 != null ) {
			javafxReferenceLookupTool1.setReferencedObject( javafxLookupTool1Obj );
		}

		if( popObj == null ) {
			javafxLookupTool2Obj = null;
		}
		else {
			javafxLookupTool2Obj = (IGiKbToolObj)popObj.getOptionalLookupTool2( javafxIsInitializing );
		}
		if( javafxReferenceLookupTool2 != null ) {
			javafxReferenceLookupTool2.setReferencedObject( javafxLookupTool2Obj );
		}

		if( popObj == null ) {
			javafxLookupTool3Obj = null;
		}
		else {
			javafxLookupTool3Obj = (IGiKbToolObj)popObj.getOptionalLookupTool3( javafxIsInitializing );
		}
		if( javafxReferenceLookupTool3 != null ) {
			javafxReferenceLookupTool3.setReferencedObject( javafxLookupTool3Obj );
		}

		if( popObj == null ) {
			javafxLookupTool4Obj = null;
		}
		else {
			javafxLookupTool4Obj = (IGiKbToolObj)popObj.getOptionalLookupTool4( javafxIsInitializing );
		}
		if( javafxReferenceLookupTool4 != null ) {
			javafxReferenceLookupTool4.setReferencedObject( javafxLookupTool4Obj );
		}

		if( popObj == null ) {
			javafxLookupTool5Obj = null;
		}
		else {
			javafxLookupTool5Obj = (IGiKbToolObj)popObj.getOptionalLookupTool5( javafxIsInitializing );
		}
		if( javafxReferenceLookupTool5 != null ) {
			javafxReferenceLookupTool5.setReferencedObject( javafxLookupTool5Obj );
		}

		if( popObj == null ) {
			javafxLookupTool6Obj = null;
		}
		else {
			javafxLookupTool6Obj = (IGiKbToolObj)popObj.getOptionalLookupTool6( javafxIsInitializing );
		}
		if( javafxReferenceLookupTool6 != null ) {
			javafxReferenceLookupTool6.setReferencedObject( javafxLookupTool6Obj );
		}

		if( popObj == null ) {
			javafxLookupTool7Obj = null;
		}
		else {
			javafxLookupTool7Obj = (IGiKbToolObj)popObj.getOptionalLookupTool7( javafxIsInitializing );
		}
		if( javafxReferenceLookupTool7 != null ) {
			javafxReferenceLookupTool7.setReferencedObject( javafxLookupTool7Obj );
		}

		if( popObj == null ) {
			getJavaFXEditorId().setInt16Value( null );
		}
		else {
			getJavaFXEditorId().setInt16Value( popObj.getRequiredId() );
		}

		if( popObj == null ) {
			getJavaFXEditorName().setStringValue( null );
		}
		else {
			getJavaFXEditorName().setStringValue( popObj.getRequiredName() );
		}

		if( popObj == null ) {
			getJavaFXEditorDescr().setStringValue( null );
		}
		else {
			getJavaFXEditorDescr().setStringValue( popObj.getOptionalDescr() );
		}

		if( popObj == null ) {
			getJavaFXEditorRevisionString().setStringValue( null );
		}
		else {
			getJavaFXEditorRevisionString().setStringValue( popObj.getOptionalRevisionString() );
		}

		if( popObj == null ) {
			getJavaFXEditorIsSupported().setBooleanValue( null );
		}
		else {
			getJavaFXEditorIsSupported().setBooleanValue( popObj.getRequiredIsSupported() );
		}

		if( popObj == null ) {
			getJavaFXEditorGenerate().setBooleanValue( null );
		}
		else {
			getJavaFXEditorGenerate().setBooleanValue( popObj.getRequiredGenerate() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbToolSetObj focus = getJavaFXFocusAsToolSet();
		IGiKbToolSetEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbToolSetEditObj)(focus.getEdit());
		}
		else {
			editObj = null;
		}
		if( editObj == null ) {
			throw IYCFUsageException.getService().getInstance( getClass(),
				S_ProcName,
				Inz.s("cflibjavafx.common.PaneIsUnfocusedOrNotEditing"),
				Inz.x("cflibjavafx.common.PaneIsUnfocusedOrNotEditing") );
		}

		javafxLookupTool0Obj = (IGiKbToolObj)( javafxReferenceLookupTool0.getReferencedObject() );
		editObj.setRequiredLookupTool0( javafxLookupTool0Obj );

		javafxLookupTool1Obj = (IGiKbToolObj)( javafxReferenceLookupTool1.getReferencedObject() );
		editObj.setOptionalLookupTool1( javafxLookupTool1Obj );

		javafxLookupTool2Obj = (IGiKbToolObj)( javafxReferenceLookupTool2.getReferencedObject() );
		editObj.setOptionalLookupTool2( javafxLookupTool2Obj );

		javafxLookupTool3Obj = (IGiKbToolObj)( javafxReferenceLookupTool3.getReferencedObject() );
		editObj.setOptionalLookupTool3( javafxLookupTool3Obj );

		javafxLookupTool4Obj = (IGiKbToolObj)( javafxReferenceLookupTool4.getReferencedObject() );
		editObj.setOptionalLookupTool4( javafxLookupTool4Obj );

		javafxLookupTool5Obj = (IGiKbToolObj)( javafxReferenceLookupTool5.getReferencedObject() );
		editObj.setOptionalLookupTool5( javafxLookupTool5Obj );

		javafxLookupTool6Obj = (IGiKbToolObj)( javafxReferenceLookupTool6.getReferencedObject() );
		editObj.setOptionalLookupTool6( javafxLookupTool6Obj );

		javafxLookupTool7Obj = (IGiKbToolObj)( javafxReferenceLookupTool7.getReferencedObject() );
		editObj.setOptionalLookupTool7( javafxLookupTool7Obj );

		if( getJavaFXEditorName().getStringValue() == null ) {
			editObj.setRequiredName( "" );
		}
		else {
			editObj.setRequiredName( getJavaFXEditorName().getStringValue() );
		}

		if( ( getJavaFXEditorDescr().getStringValue() != null ) && ( getJavaFXEditorDescr().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalDescr( null );
		}
		else {
			editObj.setOptionalDescr( getJavaFXEditorDescr().getStringValue() );
		}

		if( ( getJavaFXEditorRevisionString().getStringValue() != null ) && ( getJavaFXEditorRevisionString().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalRevisionString( null );
		}
		else {
			editObj.setOptionalRevisionString( getJavaFXEditorRevisionString().getStringValue() );
		}

		editObj.setRequiredIsSupported( getJavaFXEditorIsSupported().getBooleanValue() );

		editObj.setRequiredGenerate( getJavaFXEditorGenerate().getBooleanValue() );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbToolSetObj focus = getJavaFXFocusAsToolSet();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbToolSetEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbToolSetEditObj)focus.getEdit();
		}
		else {
			editObj = null;
		}
		switch( value ) {
			case Unknown:
				switch( oldValue ) {
					case Unknown:
						break;
					default:
						if( editObj != null ) {
							editObj.endEdit();
							editObj = null;
						}
						break;
				}
				break;
			case Add:
				switch( oldValue ) {
					case Unknown:
					case Add:
					case View:
						if( editObj == null ) {
							if( focus != null ) {
								if( ! focus.getIsNew() ) {
									throw IYCFUsageException.getService().getInstance( getClass(),
										S_ProcName,
										Inz.x("cflibjavafx.common.MustBeNew"),
										Inz.s("cflibjavafx.common.MustBeNew") );
								}
								editObj = (IGiKbToolSetEditObj)focus.beginEdit();
								if( editObj == null ) {
									throw IYCFUsageException.getService().getInstance( getClass(),
										S_ProcName,
										Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
										Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
								}
							}
							else {
								throw IYCFNullArgumentException.getService().getInstance( getClass(),
									S_ProcName,
									0,
									"focus" );
							}
						}
						break;
					case Edit:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							Inz.x("cflibjavafx.common.CannotTransitionEditToAdd"),
							Inz.s("cflibjavafx.common.CannotTransitionEditToAdd") );
					case Update:
						if( ( editObj == null ) || ( ! editObj.getIsNew() ) ) {
							throw IYCFUsageException.getService().getInstance( getClass(),
								S_ProcName,
								Inz.x("cflibjavafx.common.CannotTransitionUpdateToAdd"),
								Inz.s("cflibjavafx.common.CannotTransitionUpdateToAdd") );
						}
						break;
					case Delete:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							Inz.x("cflibjavafx.common.CannotTransitionDeleteToAdd"),
							Inz.s("cflibjavafx.common.CannotTransitionDeleteToAdd") );
					default:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							Inz.x("cflibjavafx.common.CannotTransitionDefaultToAdd"),
							Inz.s("cflibjavafx.common.CannotTransitionDefaultToAdd") );
				}
				break;
			case View:
				switch( oldValue ) {
					case Unknown:
						break;
					case View:
						break;
					case Edit:
						break;
					case Update:
						break;
					case Delete:
						break;
					default:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToView"), oldValue),
							String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToView"), oldValue) );
				}
				if( editObj != null ) {
					editObj.endEdit();
					editObj = null;
				}
				break;
			case Edit:
				switch( oldValue ) {
					case Unknown:
						if( editObj == null ) {
							editObj = (IGiKbToolSetEditObj)focus.beginEdit();
							if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
							}
						}
						break;
					case View:
						if( editObj == null ) {
							editObj = (IGiKbToolSetEditObj)focus.beginEdit();
							if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
							}
						}
						break;
					case Edit:
						if( editObj == null ) {
							editObj = (IGiKbToolSetEditObj)focus.beginEdit();
							if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
							}
						}
						break;
					case Update:
						if( editObj == null ) {
							throw IYCFUsageException.getService().getInstance( getClass(),
								S_ProcName,
								String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToEdit"), oldValue),
								String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToEdit"), oldValue) );
						}
						break;
					default:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToEdit"), oldValue),
							String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToEdit"), oldValue) );
				}
				break;
			case Update:
				if( ( oldValue != CFPane.PaneMode.Edit ) && ( oldValue != CFPane.PaneMode.Add ) ) {
					throw IYCFUsageException.getService().getInstance( getClass(),
						S_ProcName,
						String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToUpdate"), oldValue),
						String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToUpdate"), oldValue) );
				}
				super.setPaneMode( value );
				if( editObj != null ) {
					postFields();
					if( editObj.getIsNew() ) {
						focus = (IGiKbToolSetObj)editObj.create();
						setJavaFXFocus( focus );
					}
					else {
						editObj.update();
					}
					editObj = null;
				}
				setPaneMode( CFPane.PaneMode.View );
				break;
			case Delete:
				switch( oldValue ) {
					case View:
						if( focus != null ) {
							if( editObj == null ) {
								editObj = (IGiKbToolSetEditObj)focus.beginEdit();
								if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
								}
							}
						}
						break;
					case Edit:
						if( focus != null ) {
							if( editObj == null ) {
								editObj = (IGiKbToolSetEditObj)focus.beginEdit();
								if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
								}
							}
						}
						break;
					case Update:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToDelete"), oldValue),
							String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToDelete"), oldValue) );
					case Delete:
						if( editObj == null ) {
							editObj = (IGiKbToolSetEditObj)focus.beginEdit();
							if( editObj == null ) {
								throw IYCFUsageException.getService().getInstance( getClass(),
									S_ProcName,
									Inz.x("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition"),
									Inz.s("cflibjavafx.common.ExpectedBeginEditToReturnNewEdition") );
							}
						}
						break;
					default:
						throw IYCFUsageException.getService().getInstance( getClass(),
							S_ProcName,
							String.format(Inz.x("cflibjavafx.common.CannotTransitionOldValueToDelete"), oldValue),
							String.format(Inz.s("cflibjavafx.common.CannotTransitionOldValueToDelete"), oldValue) );
				}
				editObj.deleteInstance();
				editObj = null;
				setJavaFXFocus( null );
				setPaneMode( CFPane.PaneMode.Unknown );
				break;
			default:
				switch( oldValue ) {
					case Unknown:
						break;
					default:
						if( editObj != null ) {
							editObj.endEdit();
							editObj = null;
						}
						break;
				}
				break;
		}
		super.setPaneMode( value );
		populateFields();
		adjustComponentEnableStates();
	}

	public void adjustComponentEnableStates() {
		CFPane.PaneMode mode = getPaneMode();
		boolean isEditing;
		switch( mode ) {
			case Unknown:
			case View:
			case Delete:
				isEditing = false;
				break;
			case Add:
			case Edit:
			case Update:
				isEditing = true;
				break;
			default:
				isEditing = false;
				break;
		}
		if( isEditing ) {
			IGiKbToolSetObj focus = getJavaFXFocusAsToolSet();
			if( focus == null ) {
				isEditing = false;
			}
			else if( null == focus.getEdit() ) {
				isEditing = false;
			}
		}
		if( javafxReferenceLookupTool0 != null ) {
			javafxReferenceLookupTool0.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupTool1 != null ) {
			javafxReferenceLookupTool1.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupTool2 != null ) {
			javafxReferenceLookupTool2.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupTool3 != null ) {
			javafxReferenceLookupTool3.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupTool4 != null ) {
			javafxReferenceLookupTool4.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupTool5 != null ) {
			javafxReferenceLookupTool5.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupTool6 != null ) {
			javafxReferenceLookupTool6.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupTool7 != null ) {
			javafxReferenceLookupTool7.setCustomDisable( ! isEditing );
		}
		if( javafxEditorId != null ) {
			javafxEditorId.setDisable( true );
		}
		if( javafxEditorName != null ) {
			javafxEditorName.setDisable( ! isEditing );
		}
		if( javafxEditorDescr != null ) {
			javafxEditorDescr.setDisable( ! isEditing );
		}
		if( javafxEditorRevisionString != null ) {
			javafxEditorRevisionString.setDisable( ! isEditing );
		}
		if( javafxEditorIsSupported != null ) {
			javafxEditorIsSupported.setDisable( ! isEditing );
		}
		if( javafxEditorGenerate != null ) {
			javafxEditorGenerate.setDisable( ! isEditing );
		}
	}
}
