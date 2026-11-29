// Description: Java 25 JavaFX Attribute Pane implementation for GenFile.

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
 *	GiKbJavaFXGenFileAttrPane JavaFX Attribute Pane implementation
 *	for GenFile.
 */
public class GiKbJavaFXGenFileAttrPane
extends CFGridPane
implements IGiKbJavaFXGenFilePaneCommon
{
	protected ICFFormManager cfFormManager = null;
	protected IGiKbJavaFXSchema javafxSchema = null;
	boolean javafxIsInitializing = true;

	protected class RuleTypeCFLabel
		extends CFLabel
	{
		public RuleTypeCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.LookupRuleType.EffLabel"));
		}
	}

	protected class CallbackRuleTypeChosen
	implements IGiKbJavaFXRuleTypeChosen
	{
		public CallbackRuleTypeChosen() {
		}

		public void choseRuleType( IGiKbRuleTypeObj value ) {
			if( javafxReferenceLookupRuleType != null ) {
				IGiKbGenFileObj cur = getJavaFXFocusAsGenFile();
				if( cur != null ) {
					IGiKbGenFileEditObj editObj = (IGiKbGenFileEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupRuleType.setReferencedObject( value );
							editObj.setRequiredLookupRuleType( value );
						}
					}
				}
			}
		}
	}

	protected class RuleTypeReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			IGiKbRuleTypeObj referencedObj = (IGiKbRuleTypeObj)javafxReferenceLookupRuleType.getReferencedObject();
			java.util.List<IGiKbRuleTypeObj> listOfRuleType = null;
			listOfRuleType = schemaObj.getRuleTypeTableObj().readAllRuleType();
			if( listOfRuleType == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfRuleType" );
			}
			Collection<IGiKbRuleTypeObj> cltn = listOfRuleType;
			CFBorderPane form = javafxSchema.getRuleTypeFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackRuleTypeChosen() );
			((IGiKbJavaFXRuleTypePaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbRuleTypeObj referencedObj = (IGiKbRuleTypeObj)javafxReferenceLookupRuleType.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbRuleType.CLASS_CODE ) {
						form = javafxSchema.getRuleTypeFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXRuleTypePaneCommon spec = (IGiKbJavaFXRuleTypePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbRuleTypeObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class RuleTypeCFReferenceEditor
		extends CFReferenceEditor
	{
		public RuleTypeCFReferenceEditor() {
			super( new RuleTypeReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.RuleType.EffLabel" );
		}
	}

	protected class ToolSetCFLabel
		extends CFLabel
	{
		public ToolSetCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.LookupToolSet.EffLabel"));
		}
	}

	protected class CallbackToolSetChosen
	implements IGiKbJavaFXToolSetChosen
	{
		public CallbackToolSetChosen() {
		}

		public void choseToolSet( IGiKbToolSetObj value ) {
			if( javafxReferenceLookupToolSet != null ) {
				IGiKbGenFileObj cur = getJavaFXFocusAsGenFile();
				if( cur != null ) {
					IGiKbGenFileEditObj editObj = (IGiKbGenFileEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupToolSet.setReferencedObject( value );
							editObj.setRequiredLookupToolSet( value );
						}
					}
				}
			}
		}
	}

	protected class ToolSetReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			IGiKbToolSetObj referencedObj = (IGiKbToolSetObj)javafxReferenceLookupToolSet.getReferencedObject();
			java.util.List<IGiKbToolSetObj> listOfToolSet = null;
			listOfToolSet = schemaObj.getToolSetTableObj().readAllToolSet();
			if( listOfToolSet == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfToolSet" );
			}
			Collection<IGiKbToolSetObj> cltn = listOfToolSet;
			CFBorderPane form = javafxSchema.getToolSetFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackToolSetChosen() );
			((IGiKbJavaFXToolSetPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbToolSetObj referencedObj = (IGiKbToolSetObj)javafxReferenceLookupToolSet.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbToolSet.CLASS_CODE ) {
						form = javafxSchema.getToolSetFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXToolSetPaneCommon spec = (IGiKbJavaFXToolSetPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbToolSetObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class ToolSetCFReferenceEditor
		extends CFReferenceEditor
	{
		public ToolSetCFReferenceEditor() {
			super( new ToolSetReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.ToolSet.EffLabel" );
		}
	}

	protected class ScopeDefCFLabel
		extends CFLabel
	{
		public ScopeDefCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.LookupScopeDef.EffLabel"));
		}
	}

	protected class CallbackScopeDefChosen
	implements IGiKbJavaFXDefClassChosen
	{
		public CallbackScopeDefChosen() {
		}

		public void choseDefClass( IGiKbDefClassObj value ) {
			if( javafxReferenceLookupScopeDef != null ) {
				IGiKbGenFileObj cur = getJavaFXFocusAsGenFile();
				if( cur != null ) {
					IGiKbGenFileEditObj editObj = (IGiKbGenFileEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupScopeDef.setReferencedObject( value );
							editObj.setOptionalLookupScopeDef( value );
						}
					}
				}
			}
		}
	}

	protected class ScopeDefReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			IGiKbDefClassObj referencedObj = (IGiKbDefClassObj)javafxReferenceLookupScopeDef.getReferencedObject();
			java.util.List<IGiKbDefClassObj> listOfDefClass = null;
			listOfDefClass = schemaObj.getDefClassTableObj().readAllDefClass();
			if( listOfDefClass == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfDefClass" );
			}
			Collection<IGiKbDefClassObj> cltn = listOfDefClass;
			CFBorderPane form = javafxSchema.getDefClassFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackScopeDefChosen() );
			((IGiKbJavaFXDefClassPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbDefClassObj referencedObj = (IGiKbDefClassObj)javafxReferenceLookupScopeDef.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbDefClass.CLASS_CODE ) {
						form = javafxSchema.getDefClassFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXDefClassPaneCommon spec = (IGiKbJavaFXDefClassPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbDefClassObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class ScopeDefCFReferenceEditor
		extends CFReferenceEditor
	{
		public ScopeDefCFReferenceEditor() {
			super( new ScopeDefReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.ScopeDef.EffLabel" );
		}
	}

	protected class GenDefCFLabel
		extends CFLabel
	{
		public GenDefCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.LookupGenDef.EffLabel"));
		}
	}

	protected class CallbackGenDefChosen
	implements IGiKbJavaFXDefClassChosen
	{
		public CallbackGenDefChosen() {
		}

		public void choseDefClass( IGiKbDefClassObj value ) {
			if( javafxReferenceLookupGenDef != null ) {
				IGiKbGenFileObj cur = getJavaFXFocusAsGenFile();
				if( cur != null ) {
					IGiKbGenFileEditObj editObj = (IGiKbGenFileEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupGenDef.setReferencedObject( value );
							editObj.setRequiredLookupGenDef( value );
						}
					}
				}
			}
		}
	}

	protected class GenDefReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			IGiKbDefClassObj referencedObj = (IGiKbDefClassObj)javafxReferenceLookupGenDef.getReferencedObject();
			java.util.List<IGiKbDefClassObj> listOfDefClass = null;
			listOfDefClass = schemaObj.getDefClassTableObj().readAllDefClass();
			if( listOfDefClass == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"listOfDefClass" );
			}
			Collection<IGiKbDefClassObj> cltn = listOfDefClass;
			CFBorderPane form = javafxSchema.getDefClassFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackGenDefChosen() );
			((IGiKbJavaFXDefClassPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbDefClassObj referencedObj = (IGiKbDefClassObj)javafxReferenceLookupGenDef.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbDefClass.CLASS_CODE ) {
						form = javafxSchema.getDefClassFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXDefClassPaneCommon spec = (IGiKbJavaFXDefClassPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbDefClassObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class GenDefCFReferenceEditor
		extends CFReferenceEditor
	{
		public GenDefCFReferenceEditor() {
			super( new GenDefReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.GenDef.EffLabel" );
		}
	}

	protected class ProbeCFLabel
		extends CFLabel
	{
		public ProbeCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.LookupProbe.EffLabel"));
		}
	}

	protected class CallbackProbeChosen
	implements IGiKbJavaFXGenItemChosen
	{
		public CallbackProbeChosen() {
		}

		public void choseGenItem( IGiKbGenItemObj value ) {
			if( javafxReferenceLookupProbe != null ) {
				IGiKbGenFileObj cur = getJavaFXFocusAsGenFile();
				if( cur != null ) {
					IGiKbGenFileEditObj editObj = (IGiKbGenFileEditObj)cur.getEdit();
					if( null != editObj ) {
						CFPane.PaneMode curMode = getPaneMode();
						if( ( curMode == CFPane.PaneMode.Add ) || ( curMode == CFPane.PaneMode.Edit ) ) {
							javafxReferenceLookupProbe.setReferencedObject( value );
							editObj.setOptionalLookupProbe( value );
						}
					}
				}
			}
		}
	}

	protected class ProbeReferenceCallback
	implements ICFReferenceCallback
	{
		public void chose( ICFLibAnyObj value ) {
			final String S_ProcName = "chose";
			Node cont;
			IGiKbSchemaObj schemaObj = (IGiKbSchemaObj)javafxSchema.getSchema();
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			IGiKbGenItemObj referencedObj = (IGiKbGenItemObj)javafxReferenceLookupProbe.getReferencedObject();
			java.util.List<IGiKbGenItemObj> listOfGenItem = null;
			Collection<IGiKbGenItemObj> cltn = null;
			CFBorderPane form = javafxSchema.getGenItemFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackProbeChosen() );
			((IGiKbJavaFXGenItemPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGenFileObj focus = getEffJavaFXFocus();
			if( focus != null ) {
				IGiKbGenItemObj referencedObj = (IGiKbGenItemObj)javafxReferenceLookupProbe.getReferencedObject();
				CFBorderPane form = null;
				if( referencedObj != null ) {
					int classCode = referencedObj.getClassCode();
					IGiKbSchema.ClassMapEntry entry = IGiKbSchema.getClassMapByRuntimeClassCode(classCode);
					int backingClassCode = entry.getBackingClassCode();
					if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenItem.CLASS_CODE ) {
						form = javafxSchema.getGenItemFactory().newAddForm( cfFormManager, referencedObj, null, true );
						IGiKbJavaFXGenItemPaneCommon spec = (IGiKbJavaFXGenItemPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenIterator.CLASS_CODE ) {
						IGiKbGenIteratorObj obj = (IGiKbGenIteratorObj)referencedObj;
						form = javafxSchema.getGenIteratorFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGenIteratorPaneCommon spec = (IGiKbJavaFXGenIteratorPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenReference.CLASS_CODE ) {
						IGiKbGenReferenceObj obj = (IGiKbGenReferenceObj)referencedObj;
						form = javafxSchema.getGenReferenceFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGenReferencePaneCommon spec = (IGiKbJavaFXGenReferencePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenRule.CLASS_CODE ) {
						IGiKbGenRuleObj obj = (IGiKbGenRuleObj)referencedObj;
						form = javafxSchema.getGenRuleFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGenRulePaneCommon spec = (IGiKbJavaFXGenRulePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenTrunc.CLASS_CODE ) {
						IGiKbGenTruncObj obj = (IGiKbGenTruncObj)referencedObj;
						form = javafxSchema.getGenTruncFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGenTruncPaneCommon spec = (IGiKbJavaFXGenTruncPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenFile.CLASS_CODE ) {
						IGiKbGenFileObj obj = (IGiKbGenFileObj)referencedObj;
						form = javafxSchema.getGenFileFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGenFilePaneCommon spec = (IGiKbJavaFXGenFilePaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else if( entry.getSchemaName().equals("GiKb") && backingClassCode == IGiKbGenBind.CLASS_CODE ) {
						IGiKbGenBindObj obj = (IGiKbGenBindObj)referencedObj;
						form = javafxSchema.getGenBindFactory().newAddForm( cfFormManager, obj, null, true );
						IGiKbJavaFXGenBindPaneCommon spec = (IGiKbJavaFXGenBindPaneCommon)form;
						spec.setJavaFXFocus( referencedObj );
						spec.setPaneMode( CFPane.PaneMode.View );
					}
					else {
						throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
							S_ProcName,
							"javaFXFocus",
							focus,
							"IGiKbGenItemObj, IGiKbGenIteratorObj, IGiKbGenReferenceObj, IGiKbGenRuleObj, IGiKbGenTruncObj, IGiKbGenFileObj, IGiKbGenBindObj" );
					}
					cfFormManager.pushForm( form );
				}
			}
		}
	}

	protected class ProbeCFReferenceEditor
		extends CFReferenceEditor
	{
		public ProbeCFReferenceEditor() {
			super( new ProbeReferenceCallback() );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.Probe.EffLabel" );
		}
	}

	protected class ItemIdCFLabel
		extends CFLabel
	{
		public ItemIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.ItemId.EffLabel"));
		}
	}

	protected class ItemIdEditor
		extends CFInt64Editor
	{
		public ItemIdEditor() {
			super();
			setMinValue( IGiKbGenItem.ITEMID_MIN_VALUE );
			setMaxValue( IGiKbGenItem.ITEMID_MAX_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.ItemId.EffLabel" );
		}
	}

	protected class NameCFLabel
		extends CFLabel
	{
		public NameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.Name.EffLabel"));
		}
	}

	protected class NameEditor
		extends CFStringEditor
	{
		public NameEditor() {
			super();
			setMaxLen( 127 );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.Name.EffLabel" );
		}
	}

	protected class GelExecutableTenantIdCFLabel
		extends CFLabel
	{
		public GelExecutableTenantIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.GelExecutableTenantId.EffLabel"));
		}
	}

	protected class GelExecutableTenantIdEditor
		extends CFInt64Editor
	{
		public GelExecutableTenantIdEditor() {
			super();
			setMinValue( IGiKbGenItem.GELEXECUTABLETENANTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.GelExecutableTenantId.EffLabel" );
		}
	}

	protected class GelExecutableGelCacheIdCFLabel
		extends CFLabel
	{
		public GelExecutableGelCacheIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.GelExecutableGelCacheId.EffLabel"));
		}
	}

	protected class GelExecutableGelCacheIdEditor
		extends CFInt64Editor
	{
		public GelExecutableGelCacheIdEditor() {
			super();
			setMinValue( IGiKbGenItem.GELEXECUTABLEGELCACHEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.GelExecutableGelCacheId.EffLabel" );
		}
	}

	protected class GelExecutableIdCFLabel
		extends CFLabel
	{
		public GelExecutableIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenItem.AttrPane.GelExecutableId.EffLabel"));
		}
	}

	protected class GelExecutableIdEditor
		extends CFInt64Editor
	{
		public GelExecutableIdEditor() {
			super();
			setMinValue( IGiKbGenItem.GELEXECUTABLEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenItem.AttrPane.GelExecutableId.EffLabel" );
		}
	}

	protected class DefinedNearCFLabel
		extends CFLabel
	{
		public DefinedNearCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenRule.AttrPane.DefinedNear.EffLabel"));
		}
	}

	protected class DefinedNearEditor
		extends CFStringEditor
	{
		public DefinedNearEditor() {
			super();
			setMaxLen( 2000 );
			setFieldNameInzTag( "gikb.javafx.GenRule.AttrPane.DefinedNear.EffLabel" );
		}
	}

	protected class BodyCFLabel
		extends CFLabel
	{
		public BodyCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenRule.AttrPane.Body.EffLabel"));
		}
	}

	protected class BodyEditor
		extends CFTextEditor
	{
		public BodyEditor() {
			super();
			setMaxLen( 999999 );
			setFieldNameInzTag( "gikb.javafx.GenRule.AttrPane.Body.EffLabel" );
			setPrefHeight( 10 * 20 );
			setMinHeight( 10 * 20 );
		}
	}

	protected class BodyTenantIdCFLabel
		extends CFLabel
	{
		public BodyTenantIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenRule.AttrPane.BodyTenantId.EffLabel"));
		}
	}

	protected class BodyTenantIdEditor
		extends CFInt64Editor
	{
		public BodyTenantIdEditor() {
			super();
			setMinValue( IGiKbGenRule.BODYTENANTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenRule.AttrPane.BodyTenantId.EffLabel" );
		}
	}

	protected class BodyGelCacheIdCFLabel
		extends CFLabel
	{
		public BodyGelCacheIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenRule.AttrPane.BodyGelCacheId.EffLabel"));
		}
	}

	protected class BodyGelCacheIdEditor
		extends CFInt64Editor
	{
		public BodyGelCacheIdEditor() {
			super();
			setMinValue( IGiKbGenRule.BODYGELCACHEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenRule.AttrPane.BodyGelCacheId.EffLabel" );
		}
	}

	protected class BodyGelIdCFLabel
		extends CFLabel
	{
		public BodyGelIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenRule.AttrPane.BodyGelId.EffLabel"));
		}
	}

	protected class BodyGelIdEditor
		extends CFInt64Editor
	{
		public BodyGelIdEditor() {
			super();
			setMinValue( IGiKbGenRule.BODYGELID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenRule.AttrPane.BodyGelId.EffLabel" );
		}
	}

	protected class GenerateOnceCFLabel
		extends CFLabel
	{
		public GenerateOnceCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.GenerateOnce.EffLabel"));
		}
	}

	protected class GenerateOnceEditor
		extends CFStringEditor
	{
		public GenerateOnceEditor() {
			super();
			setMaxLen( 8 );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.GenerateOnce.EffLabel" );
		}
	}

	protected class SourceBundleCFLabel
		extends CFLabel
	{
		public SourceBundleCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.SourceBundle.EffLabel"));
		}
	}

	protected class SourceBundleEditor
		extends CFStringEditor
	{
		public SourceBundleEditor() {
			super();
			setMaxLen( 1024 );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.SourceBundle.EffLabel" );
		}
	}

	protected class SourceBundleTenantIdCFLabel
		extends CFLabel
	{
		public SourceBundleTenantIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.SourceBundleTenantId.EffLabel"));
		}
	}

	protected class SourceBundleTenantIdEditor
		extends CFInt64Editor
	{
		public SourceBundleTenantIdEditor() {
			super();
			setMinValue( IGiKbGenFile.SOURCEBUNDLETENANTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.SourceBundleTenantId.EffLabel" );
		}
	}

	protected class SourceBundleGelCacheIdCFLabel
		extends CFLabel
	{
		public SourceBundleGelCacheIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.SourceBundleGelCacheId.EffLabel"));
		}
	}

	protected class SourceBundleGelCacheIdEditor
		extends CFInt64Editor
	{
		public SourceBundleGelCacheIdEditor() {
			super();
			setMinValue( IGiKbGenFile.SOURCEBUNDLEGELCACHEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.SourceBundleGelCacheId.EffLabel" );
		}
	}

	protected class SourceBundleGelIdCFLabel
		extends CFLabel
	{
		public SourceBundleGelIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.SourceBundleGelId.EffLabel"));
		}
	}

	protected class SourceBundleGelIdEditor
		extends CFInt64Editor
	{
		public SourceBundleGelIdEditor() {
			super();
			setMinValue( IGiKbGenFile.SOURCEBUNDLEGELID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.SourceBundleGelId.EffLabel" );
		}
	}

	protected class ModuleNameCFLabel
		extends CFLabel
	{
		public ModuleNameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ModuleName.EffLabel"));
		}
	}

	protected class ModuleNameEditor
		extends CFStringEditor
	{
		public ModuleNameEditor() {
			super();
			setMaxLen( 1024 );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ModuleName.EffLabel" );
		}
	}

	protected class ModuleNameTenantIdCFLabel
		extends CFLabel
	{
		public ModuleNameTenantIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ModuleNameTenantId.EffLabel"));
		}
	}

	protected class ModuleNameTenantIdEditor
		extends CFInt64Editor
	{
		public ModuleNameTenantIdEditor() {
			super();
			setMinValue( IGiKbGenFile.MODULENAMETENANTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ModuleNameTenantId.EffLabel" );
		}
	}

	protected class ModuleNameGelCacheIdCFLabel
		extends CFLabel
	{
		public ModuleNameGelCacheIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ModuleNameGelCacheId.EffLabel"));
		}
	}

	protected class ModuleNameGelCacheIdEditor
		extends CFInt64Editor
	{
		public ModuleNameGelCacheIdEditor() {
			super();
			setMinValue( IGiKbGenFile.MODULENAMEGELCACHEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ModuleNameGelCacheId.EffLabel" );
		}
	}

	protected class ModuleNameGelIdCFLabel
		extends CFLabel
	{
		public ModuleNameGelIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ModuleNameGelId.EffLabel"));
		}
	}

	protected class ModuleNameGelIdEditor
		extends CFInt64Editor
	{
		public ModuleNameGelIdEditor() {
			super();
			setMinValue( IGiKbGenFile.MODULENAMEGELID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ModuleNameGelId.EffLabel" );
		}
	}

	protected class BasePackageNameCFLabel
		extends CFLabel
	{
		public BasePackageNameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.BasePackageName.EffLabel"));
		}
	}

	protected class BasePackageNameEditor
		extends CFStringEditor
	{
		public BasePackageNameEditor() {
			super();
			setMaxLen( 1024 );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.BasePackageName.EffLabel" );
		}
	}

	protected class BasePackageTenantIdCFLabel
		extends CFLabel
	{
		public BasePackageTenantIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.BasePackageTenantId.EffLabel"));
		}
	}

	protected class BasePackageTenantIdEditor
		extends CFInt64Editor
	{
		public BasePackageTenantIdEditor() {
			super();
			setMinValue( IGiKbGenFile.BASEPACKAGETENANTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.BasePackageTenantId.EffLabel" );
		}
	}

	protected class BasePackageGelCacheIdCFLabel
		extends CFLabel
	{
		public BasePackageGelCacheIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.BasePackageGelCacheId.EffLabel"));
		}
	}

	protected class BasePackageGelCacheIdEditor
		extends CFInt64Editor
	{
		public BasePackageGelCacheIdEditor() {
			super();
			setMinValue( IGiKbGenFile.BASEPACKAGEGELCACHEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.BasePackageGelCacheId.EffLabel" );
		}
	}

	protected class BasePackageGelIdCFLabel
		extends CFLabel
	{
		public BasePackageGelIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.BasePackageGelId.EffLabel"));
		}
	}

	protected class BasePackageGelIdEditor
		extends CFInt64Editor
	{
		public BasePackageGelIdEditor() {
			super();
			setMinValue( IGiKbGenFile.BASEPACKAGEGELID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.BasePackageGelId.EffLabel" );
		}
	}

	protected class SubPackageNameCFLabel
		extends CFLabel
	{
		public SubPackageNameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.SubPackageName.EffLabel"));
		}
	}

	protected class SubPackageNameEditor
		extends CFStringEditor
	{
		public SubPackageNameEditor() {
			super();
			setMaxLen( 1024 );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.SubPackageName.EffLabel" );
		}
	}

	protected class SubPackageTenantIdCFLabel
		extends CFLabel
	{
		public SubPackageTenantIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.SubPackageTenantId.EffLabel"));
		}
	}

	protected class SubPackageTenantIdEditor
		extends CFInt64Editor
	{
		public SubPackageTenantIdEditor() {
			super();
			setMinValue( IGiKbGenFile.SUBPACKAGETENANTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.SubPackageTenantId.EffLabel" );
		}
	}

	protected class SubPackageGelCacheIdCFLabel
		extends CFLabel
	{
		public SubPackageGelCacheIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.SubPackageGelCacheId.EffLabel"));
		}
	}

	protected class SubPackageGelCacheIdEditor
		extends CFInt64Editor
	{
		public SubPackageGelCacheIdEditor() {
			super();
			setMinValue( IGiKbGenFile.SUBPACKAGEGELCACHEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.SubPackageGelCacheId.EffLabel" );
		}
	}

	protected class SubPackageGelIdCFLabel
		extends CFLabel
	{
		public SubPackageGelIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.SubPackageGelId.EffLabel"));
		}
	}

	protected class SubPackageGelIdEditor
		extends CFInt64Editor
	{
		public SubPackageGelIdEditor() {
			super();
			setMinValue( IGiKbGenFile.SUBPACKAGEGELID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.SubPackageGelId.EffLabel" );
		}
	}

	protected class ExpansionClassNameCFLabel
		extends CFLabel
	{
		public ExpansionClassNameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionClassName.EffLabel"));
		}
	}

	protected class ExpansionClassNameEditor
		extends CFStringEditor
	{
		public ExpansionClassNameEditor() {
			super();
			setMaxLen( 1024 );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionClassName.EffLabel" );
		}
	}

	protected class ExpansionClassNameTenantIdCFLabel
		extends CFLabel
	{
		public ExpansionClassNameTenantIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionClassNameTenantId.EffLabel"));
		}
	}

	protected class ExpansionClassNameTenantIdEditor
		extends CFInt64Editor
	{
		public ExpansionClassNameTenantIdEditor() {
			super();
			setMinValue( IGiKbGenFile.EXPANSIONCLASSNAMETENANTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionClassNameTenantId.EffLabel" );
		}
	}

	protected class ExpansionClassNameGelCacheIdCFLabel
		extends CFLabel
	{
		public ExpansionClassNameGelCacheIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionClassNameGelCacheId.EffLabel"));
		}
	}

	protected class ExpansionClassNameGelCacheIdEditor
		extends CFInt64Editor
	{
		public ExpansionClassNameGelCacheIdEditor() {
			super();
			setMinValue( IGiKbGenFile.EXPANSIONCLASSNAMEGELCACHEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionClassNameGelCacheId.EffLabel" );
		}
	}

	protected class ExpansionClassNameGelIdCFLabel
		extends CFLabel
	{
		public ExpansionClassNameGelIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionClassNameGelId.EffLabel"));
		}
	}

	protected class ExpansionClassNameGelIdEditor
		extends CFInt64Editor
	{
		public ExpansionClassNameGelIdEditor() {
			super();
			setMinValue( IGiKbGenFile.EXPANSIONCLASSNAMEGELID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionClassNameGelId.EffLabel" );
		}
	}

	protected class ExpansionKeyNameCFLabel
		extends CFLabel
	{
		public ExpansionKeyNameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionKeyName.EffLabel"));
		}
	}

	protected class ExpansionKeyNameEditor
		extends CFStringEditor
	{
		public ExpansionKeyNameEditor() {
			super();
			setMaxLen( 1024 );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionKeyName.EffLabel" );
		}
	}

	protected class ExpansionKeyNameTenantIdCFLabel
		extends CFLabel
	{
		public ExpansionKeyNameTenantIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionKeyNameTenantId.EffLabel"));
		}
	}

	protected class ExpansionKeyNameTenantIdEditor
		extends CFInt64Editor
	{
		public ExpansionKeyNameTenantIdEditor() {
			super();
			setMinValue( IGiKbGenFile.EXPANSIONKEYNAMETENANTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionKeyNameTenantId.EffLabel" );
		}
	}

	protected class ExpansionKeyNameGelCacheIdCFLabel
		extends CFLabel
	{
		public ExpansionKeyNameGelCacheIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionKeyNameGelCacheId.EffLabel"));
		}
	}

	protected class ExpansionKeyNameGelCacheIdEditor
		extends CFInt64Editor
	{
		public ExpansionKeyNameGelCacheIdEditor() {
			super();
			setMinValue( IGiKbGenFile.EXPANSIONKEYNAMEGELCACHEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionKeyNameGelCacheId.EffLabel" );
		}
	}

	protected class ExpansionKeyNameGelIdCFLabel
		extends CFLabel
	{
		public ExpansionKeyNameGelIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionKeyNameGelId.EffLabel"));
		}
	}

	protected class ExpansionKeyNameGelIdEditor
		extends CFInt64Editor
	{
		public ExpansionKeyNameGelIdEditor() {
			super();
			setMinValue( IGiKbGenFile.EXPANSIONKEYNAMEGELID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionKeyNameGelId.EffLabel" );
		}
	}

	protected class ExpansionFileNameCFLabel
		extends CFLabel
	{
		public ExpansionFileNameCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionFileName.EffLabel"));
		}
	}

	protected class ExpansionFileNameEditor
		extends CFStringEditor
	{
		public ExpansionFileNameEditor() {
			super();
			setMaxLen( 1024 );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionFileName.EffLabel" );
		}
	}

	protected class ExpansionFileNameTenantIdCFLabel
		extends CFLabel
	{
		public ExpansionFileNameTenantIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionFileNameTenantId.EffLabel"));
		}
	}

	protected class ExpansionFileNameTenantIdEditor
		extends CFInt64Editor
	{
		public ExpansionFileNameTenantIdEditor() {
			super();
			setMinValue( IGiKbGenFile.EXPANSIONFILENAMETENANTID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionFileNameTenantId.EffLabel" );
		}
	}

	protected class ExpansionFileNameGelCacheIdCFLabel
		extends CFLabel
	{
		public ExpansionFileNameGelCacheIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionFileNameGelCacheId.EffLabel"));
		}
	}

	protected class ExpansionFileNameGelCacheIdEditor
		extends CFInt64Editor
	{
		public ExpansionFileNameGelCacheIdEditor() {
			super();
			setMinValue( IGiKbGenFile.EXPANSIONFILENAMEGELCACHEID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionFileNameGelCacheId.EffLabel" );
		}
	}

	protected class ExpansionFileNameGelIdCFLabel
		extends CFLabel
	{
		public ExpansionFileNameGelIdCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenFile.AttrPane.ExpansionFileNameGelId.EffLabel"));
		}
	}

	protected class ExpansionFileNameGelIdEditor
		extends CFInt64Editor
	{
		public ExpansionFileNameGelIdEditor() {
			super();
			setMinValue( IGiKbGenFile.EXPANSIONFILENAMEGELID_MIN_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenFile.AttrPane.ExpansionFileNameGelId.EffLabel" );
		}
	}

	protected IGiKbRuleTypeObj javafxLookupRuleTypeObj = null;
	protected RuleTypeCFLabel javafxLabelLookupRuleType = null;
	protected RuleTypeCFReferenceEditor javafxReferenceLookupRuleType = null;
	protected IGiKbToolSetObj javafxLookupToolSetObj = null;
	protected ToolSetCFLabel javafxLabelLookupToolSet = null;
	protected ToolSetCFReferenceEditor javafxReferenceLookupToolSet = null;
	protected IGiKbDefClassObj javafxLookupScopeDefObj = null;
	protected ScopeDefCFLabel javafxLabelLookupScopeDef = null;
	protected ScopeDefCFReferenceEditor javafxReferenceLookupScopeDef = null;
	protected IGiKbDefClassObj javafxLookupGenDefObj = null;
	protected GenDefCFLabel javafxLabelLookupGenDef = null;
	protected GenDefCFReferenceEditor javafxReferenceLookupGenDef = null;
	protected IGiKbGenItemObj javafxLookupProbeObj = null;
	protected ProbeCFLabel javafxLabelLookupProbe = null;
	protected ProbeCFReferenceEditor javafxReferenceLookupProbe = null;
	protected ItemIdCFLabel javafxLabelItemId = null;
	protected ItemIdEditor javafxEditorItemId = null;
	protected NameCFLabel javafxLabelName = null;
	protected NameEditor javafxEditorName = null;
	protected GelExecutableTenantIdCFLabel javafxLabelGelExecutableTenantId = null;
	protected GelExecutableTenantIdEditor javafxEditorGelExecutableTenantId = null;
	protected GelExecutableGelCacheIdCFLabel javafxLabelGelExecutableGelCacheId = null;
	protected GelExecutableGelCacheIdEditor javafxEditorGelExecutableGelCacheId = null;
	protected GelExecutableIdCFLabel javafxLabelGelExecutableId = null;
	protected GelExecutableIdEditor javafxEditorGelExecutableId = null;
	protected DefinedNearCFLabel javafxLabelDefinedNear = null;
	protected DefinedNearEditor javafxEditorDefinedNear = null;
	protected BodyCFLabel javafxLabelBody = null;
	protected BodyEditor javafxEditorBody = null;
	protected BodyTenantIdCFLabel javafxLabelBodyTenantId = null;
	protected BodyTenantIdEditor javafxEditorBodyTenantId = null;
	protected BodyGelCacheIdCFLabel javafxLabelBodyGelCacheId = null;
	protected BodyGelCacheIdEditor javafxEditorBodyGelCacheId = null;
	protected BodyGelIdCFLabel javafxLabelBodyGelId = null;
	protected BodyGelIdEditor javafxEditorBodyGelId = null;
	protected GenerateOnceCFLabel javafxLabelGenerateOnce = null;
	protected GenerateOnceEditor javafxEditorGenerateOnce = null;
	protected SourceBundleCFLabel javafxLabelSourceBundle = null;
	protected SourceBundleEditor javafxEditorSourceBundle = null;
	protected SourceBundleTenantIdCFLabel javafxLabelSourceBundleTenantId = null;
	protected SourceBundleTenantIdEditor javafxEditorSourceBundleTenantId = null;
	protected SourceBundleGelCacheIdCFLabel javafxLabelSourceBundleGelCacheId = null;
	protected SourceBundleGelCacheIdEditor javafxEditorSourceBundleGelCacheId = null;
	protected SourceBundleGelIdCFLabel javafxLabelSourceBundleGelId = null;
	protected SourceBundleGelIdEditor javafxEditorSourceBundleGelId = null;
	protected ModuleNameCFLabel javafxLabelModuleName = null;
	protected ModuleNameEditor javafxEditorModuleName = null;
	protected ModuleNameTenantIdCFLabel javafxLabelModuleNameTenantId = null;
	protected ModuleNameTenantIdEditor javafxEditorModuleNameTenantId = null;
	protected ModuleNameGelCacheIdCFLabel javafxLabelModuleNameGelCacheId = null;
	protected ModuleNameGelCacheIdEditor javafxEditorModuleNameGelCacheId = null;
	protected ModuleNameGelIdCFLabel javafxLabelModuleNameGelId = null;
	protected ModuleNameGelIdEditor javafxEditorModuleNameGelId = null;
	protected BasePackageNameCFLabel javafxLabelBasePackageName = null;
	protected BasePackageNameEditor javafxEditorBasePackageName = null;
	protected BasePackageTenantIdCFLabel javafxLabelBasePackageTenantId = null;
	protected BasePackageTenantIdEditor javafxEditorBasePackageTenantId = null;
	protected BasePackageGelCacheIdCFLabel javafxLabelBasePackageGelCacheId = null;
	protected BasePackageGelCacheIdEditor javafxEditorBasePackageGelCacheId = null;
	protected BasePackageGelIdCFLabel javafxLabelBasePackageGelId = null;
	protected BasePackageGelIdEditor javafxEditorBasePackageGelId = null;
	protected SubPackageNameCFLabel javafxLabelSubPackageName = null;
	protected SubPackageNameEditor javafxEditorSubPackageName = null;
	protected SubPackageTenantIdCFLabel javafxLabelSubPackageTenantId = null;
	protected SubPackageTenantIdEditor javafxEditorSubPackageTenantId = null;
	protected SubPackageGelCacheIdCFLabel javafxLabelSubPackageGelCacheId = null;
	protected SubPackageGelCacheIdEditor javafxEditorSubPackageGelCacheId = null;
	protected SubPackageGelIdCFLabel javafxLabelSubPackageGelId = null;
	protected SubPackageGelIdEditor javafxEditorSubPackageGelId = null;
	protected ExpansionClassNameCFLabel javafxLabelExpansionClassName = null;
	protected ExpansionClassNameEditor javafxEditorExpansionClassName = null;
	protected ExpansionClassNameTenantIdCFLabel javafxLabelExpansionClassNameTenantId = null;
	protected ExpansionClassNameTenantIdEditor javafxEditorExpansionClassNameTenantId = null;
	protected ExpansionClassNameGelCacheIdCFLabel javafxLabelExpansionClassNameGelCacheId = null;
	protected ExpansionClassNameGelCacheIdEditor javafxEditorExpansionClassNameGelCacheId = null;
	protected ExpansionClassNameGelIdCFLabel javafxLabelExpansionClassNameGelId = null;
	protected ExpansionClassNameGelIdEditor javafxEditorExpansionClassNameGelId = null;
	protected ExpansionKeyNameCFLabel javafxLabelExpansionKeyName = null;
	protected ExpansionKeyNameEditor javafxEditorExpansionKeyName = null;
	protected ExpansionKeyNameTenantIdCFLabel javafxLabelExpansionKeyNameTenantId = null;
	protected ExpansionKeyNameTenantIdEditor javafxEditorExpansionKeyNameTenantId = null;
	protected ExpansionKeyNameGelCacheIdCFLabel javafxLabelExpansionKeyNameGelCacheId = null;
	protected ExpansionKeyNameGelCacheIdEditor javafxEditorExpansionKeyNameGelCacheId = null;
	protected ExpansionKeyNameGelIdCFLabel javafxLabelExpansionKeyNameGelId = null;
	protected ExpansionKeyNameGelIdEditor javafxEditorExpansionKeyNameGelId = null;
	protected ExpansionFileNameCFLabel javafxLabelExpansionFileName = null;
	protected ExpansionFileNameEditor javafxEditorExpansionFileName = null;
	protected ExpansionFileNameTenantIdCFLabel javafxLabelExpansionFileNameTenantId = null;
	protected ExpansionFileNameTenantIdEditor javafxEditorExpansionFileNameTenantId = null;
	protected ExpansionFileNameGelCacheIdCFLabel javafxLabelExpansionFileNameGelCacheId = null;
	protected ExpansionFileNameGelCacheIdEditor javafxEditorExpansionFileNameGelCacheId = null;
	protected ExpansionFileNameGelIdCFLabel javafxLabelExpansionFileNameGelId = null;
	protected ExpansionFileNameGelIdEditor javafxEditorExpansionFileNameGelId = null;

	public GiKbJavaFXGenFileAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGenFileObj argFocus ) {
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
		setJavaFXFocusAsGenFile( argFocus );
		setPadding( new Insets(5) );
		setHgap( 5 );
		setVgap( 5 );
		setAlignment( Pos.CENTER );
		ColumnConstraints column1 = new ColumnConstraints();
		column1.setPercentWidth( 100 );
		getColumnConstraints().addAll( column1 );
		int gridRow = 0;
		label = getJavaFXLabelLookupRuleType();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupRuleType();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupToolSet();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupToolSet();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupScopeDef();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupScopeDef();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupGenDef();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupGenDef();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelLookupProbe();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		reference = getJavaFXReferenceLookupProbe();
		setHalignment( reference, HPos.LEFT );
		add( reference, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelItemId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorItemId();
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

		label = getJavaFXLabelGelExecutableTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorGelExecutableTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelGelExecutableGelCacheId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorGelExecutableGelCacheId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelGelExecutableId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorGelExecutableId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelDefinedNear();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorDefinedNear();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelBody();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorBody();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelBodyTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorBodyTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelBodyGelCacheId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorBodyGelCacheId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelBodyGelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorBodyGelId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelGenerateOnce();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorGenerateOnce();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSourceBundle();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSourceBundle();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSourceBundleTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSourceBundleTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSourceBundleGelCacheId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSourceBundleGelCacheId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSourceBundleGelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSourceBundleGelId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelModuleName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorModuleName();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelModuleNameTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorModuleNameTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelModuleNameGelCacheId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorModuleNameGelCacheId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelModuleNameGelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorModuleNameGelId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelBasePackageName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorBasePackageName();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelBasePackageTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorBasePackageTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelBasePackageGelCacheId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorBasePackageGelCacheId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelBasePackageGelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorBasePackageGelId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSubPackageName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSubPackageName();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSubPackageTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSubPackageTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSubPackageGelCacheId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSubPackageGelCacheId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelSubPackageGelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorSubPackageGelId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionClassName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionClassName();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionClassNameTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionClassNameTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionClassNameGelCacheId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionClassNameGelCacheId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionClassNameGelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionClassNameGelId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionKeyName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionKeyName();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionKeyNameTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionKeyNameTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionKeyNameGelCacheId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionKeyNameGelCacheId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionKeyNameGelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionKeyNameGelId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionFileName();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionFileName();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionFileNameTenantId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionFileNameTenantId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionFileNameGelCacheId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionFileNameGelCacheId();
		setHalignment( ctrl, HPos.LEFT );
		add( ctrl, 0, gridRow );
		gridRow ++;

		label = getJavaFXLabelExpansionFileNameGelId();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorExpansionFileNameGelId();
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
		if( ( value == null ) || ( value instanceof IGiKbGenFileObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGenFileObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbGenFileObj getJavaFXFocusAsGenFile() {
		return( (IGiKbGenFileObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGenFile( IGiKbGenFileObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGenFileObj getEffJavaFXFocus() {
		IGiKbGenFileObj eff = (IGiKbGenFileObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbGenFileObj)eff.getEdit();
			}
		}
		return( eff );
	}

	public IGiKbRuleTypeObj getJavaFXLookupRuleTypeObj() {
		return( javafxLookupRuleTypeObj );
	}

	public void setJavaFXLookupRuleTypeObj( IGiKbRuleTypeObj value ) {
		javafxLookupRuleTypeObj = value;
	}

	public CFLabel getJavaFXLabelLookupRuleType() {
		if( javafxLabelLookupRuleType == null ) {
			javafxLabelLookupRuleType = new RuleTypeCFLabel();
		}
		return( javafxLabelLookupRuleType );
	}

	public CFReferenceEditor getJavaFXReferenceLookupRuleType() {
		if( javafxReferenceLookupRuleType == null ) {
			javafxReferenceLookupRuleType = new RuleTypeCFReferenceEditor();
		}
		return( javafxReferenceLookupRuleType );
	}

	public void setJavaFXReferenceLookupRuleType( RuleTypeCFReferenceEditor value ) {
		javafxReferenceLookupRuleType = value;
	}

	public IGiKbToolSetObj getJavaFXLookupToolSetObj() {
		return( javafxLookupToolSetObj );
	}

	public void setJavaFXLookupToolSetObj( IGiKbToolSetObj value ) {
		javafxLookupToolSetObj = value;
	}

	public CFLabel getJavaFXLabelLookupToolSet() {
		if( javafxLabelLookupToolSet == null ) {
			javafxLabelLookupToolSet = new ToolSetCFLabel();
		}
		return( javafxLabelLookupToolSet );
	}

	public CFReferenceEditor getJavaFXReferenceLookupToolSet() {
		if( javafxReferenceLookupToolSet == null ) {
			javafxReferenceLookupToolSet = new ToolSetCFReferenceEditor();
		}
		return( javafxReferenceLookupToolSet );
	}

	public void setJavaFXReferenceLookupToolSet( ToolSetCFReferenceEditor value ) {
		javafxReferenceLookupToolSet = value;
	}

	public IGiKbDefClassObj getJavaFXLookupScopeDefObj() {
		return( javafxLookupScopeDefObj );
	}

	public void setJavaFXLookupScopeDefObj( IGiKbDefClassObj value ) {
		javafxLookupScopeDefObj = value;
	}

	public CFLabel getJavaFXLabelLookupScopeDef() {
		if( javafxLabelLookupScopeDef == null ) {
			javafxLabelLookupScopeDef = new ScopeDefCFLabel();
		}
		return( javafxLabelLookupScopeDef );
	}

	public CFReferenceEditor getJavaFXReferenceLookupScopeDef() {
		if( javafxReferenceLookupScopeDef == null ) {
			javafxReferenceLookupScopeDef = new ScopeDefCFReferenceEditor();
		}
		return( javafxReferenceLookupScopeDef );
	}

	public void setJavaFXReferenceLookupScopeDef( ScopeDefCFReferenceEditor value ) {
		javafxReferenceLookupScopeDef = value;
	}

	public IGiKbDefClassObj getJavaFXLookupGenDefObj() {
		return( javafxLookupGenDefObj );
	}

	public void setJavaFXLookupGenDefObj( IGiKbDefClassObj value ) {
		javafxLookupGenDefObj = value;
	}

	public CFLabel getJavaFXLabelLookupGenDef() {
		if( javafxLabelLookupGenDef == null ) {
			javafxLabelLookupGenDef = new GenDefCFLabel();
		}
		return( javafxLabelLookupGenDef );
	}

	public CFReferenceEditor getJavaFXReferenceLookupGenDef() {
		if( javafxReferenceLookupGenDef == null ) {
			javafxReferenceLookupGenDef = new GenDefCFReferenceEditor();
		}
		return( javafxReferenceLookupGenDef );
	}

	public void setJavaFXReferenceLookupGenDef( GenDefCFReferenceEditor value ) {
		javafxReferenceLookupGenDef = value;
	}

	public IGiKbGenItemObj getJavaFXLookupProbeObj() {
		return( javafxLookupProbeObj );
	}

	public void setJavaFXLookupProbeObj( IGiKbGenItemObj value ) {
		javafxLookupProbeObj = value;
	}

	public CFLabel getJavaFXLabelLookupProbe() {
		if( javafxLabelLookupProbe == null ) {
			javafxLabelLookupProbe = new ProbeCFLabel();
		}
		return( javafxLabelLookupProbe );
	}

	public CFReferenceEditor getJavaFXReferenceLookupProbe() {
		if( javafxReferenceLookupProbe == null ) {
			javafxReferenceLookupProbe = new ProbeCFReferenceEditor();
		}
		return( javafxReferenceLookupProbe );
	}

	public void setJavaFXReferenceLookupProbe( ProbeCFReferenceEditor value ) {
		javafxReferenceLookupProbe = value;
	}

	public ItemIdCFLabel getJavaFXLabelItemId() {
		if( javafxLabelItemId == null ) {
			javafxLabelItemId = new ItemIdCFLabel();
		}
		return( javafxLabelItemId );
	}

	public void setJavaFXLabelItemId( ItemIdCFLabel value ) {
		javafxLabelItemId = value;
	}

	public ItemIdEditor getJavaFXEditorItemId() {
		if( javafxEditorItemId == null ) {
			javafxEditorItemId = new ItemIdEditor();
		}
		return( javafxEditorItemId );
	}

	public void setJavaFXEditorItemId( ItemIdEditor value ) {
		javafxEditorItemId = value;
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

	public GelExecutableTenantIdCFLabel getJavaFXLabelGelExecutableTenantId() {
		if( javafxLabelGelExecutableTenantId == null ) {
			javafxLabelGelExecutableTenantId = new GelExecutableTenantIdCFLabel();
		}
		return( javafxLabelGelExecutableTenantId );
	}

	public void setJavaFXLabelGelExecutableTenantId( GelExecutableTenantIdCFLabel value ) {
		javafxLabelGelExecutableTenantId = value;
	}

	public GelExecutableTenantIdEditor getJavaFXEditorGelExecutableTenantId() {
		if( javafxEditorGelExecutableTenantId == null ) {
			javafxEditorGelExecutableTenantId = new GelExecutableTenantIdEditor();
		}
		return( javafxEditorGelExecutableTenantId );
	}

	public void setJavaFXEditorGelExecutableTenantId( GelExecutableTenantIdEditor value ) {
		javafxEditorGelExecutableTenantId = value;
	}

	public GelExecutableGelCacheIdCFLabel getJavaFXLabelGelExecutableGelCacheId() {
		if( javafxLabelGelExecutableGelCacheId == null ) {
			javafxLabelGelExecutableGelCacheId = new GelExecutableGelCacheIdCFLabel();
		}
		return( javafxLabelGelExecutableGelCacheId );
	}

	public void setJavaFXLabelGelExecutableGelCacheId( GelExecutableGelCacheIdCFLabel value ) {
		javafxLabelGelExecutableGelCacheId = value;
	}

	public GelExecutableGelCacheIdEditor getJavaFXEditorGelExecutableGelCacheId() {
		if( javafxEditorGelExecutableGelCacheId == null ) {
			javafxEditorGelExecutableGelCacheId = new GelExecutableGelCacheIdEditor();
		}
		return( javafxEditorGelExecutableGelCacheId );
	}

	public void setJavaFXEditorGelExecutableGelCacheId( GelExecutableGelCacheIdEditor value ) {
		javafxEditorGelExecutableGelCacheId = value;
	}

	public GelExecutableIdCFLabel getJavaFXLabelGelExecutableId() {
		if( javafxLabelGelExecutableId == null ) {
			javafxLabelGelExecutableId = new GelExecutableIdCFLabel();
		}
		return( javafxLabelGelExecutableId );
	}

	public void setJavaFXLabelGelExecutableId( GelExecutableIdCFLabel value ) {
		javafxLabelGelExecutableId = value;
	}

	public GelExecutableIdEditor getJavaFXEditorGelExecutableId() {
		if( javafxEditorGelExecutableId == null ) {
			javafxEditorGelExecutableId = new GelExecutableIdEditor();
		}
		return( javafxEditorGelExecutableId );
	}

	public void setJavaFXEditorGelExecutableId( GelExecutableIdEditor value ) {
		javafxEditorGelExecutableId = value;
	}

	public DefinedNearCFLabel getJavaFXLabelDefinedNear() {
		if( javafxLabelDefinedNear == null ) {
			javafxLabelDefinedNear = new DefinedNearCFLabel();
		}
		return( javafxLabelDefinedNear );
	}

	public void setJavaFXLabelDefinedNear( DefinedNearCFLabel value ) {
		javafxLabelDefinedNear = value;
	}

	public DefinedNearEditor getJavaFXEditorDefinedNear() {
		if( javafxEditorDefinedNear == null ) {
			javafxEditorDefinedNear = new DefinedNearEditor();
		}
		return( javafxEditorDefinedNear );
	}

	public void setJavaFXEditorDefinedNear( DefinedNearEditor value ) {
		javafxEditorDefinedNear = value;
	}

	public BodyCFLabel getJavaFXLabelBody() {
		if( javafxLabelBody == null ) {
			javafxLabelBody = new BodyCFLabel();
		}
		return( javafxLabelBody );
	}

	public void setJavaFXLabelBody( BodyCFLabel value ) {
		javafxLabelBody = value;
	}

	public BodyEditor getJavaFXEditorBody() {
		if( javafxEditorBody == null ) {
			javafxEditorBody = new BodyEditor();
		}
		return( javafxEditorBody );
	}

	public void setJavaFXEditorBody( BodyEditor value ) {
		javafxEditorBody = value;
	}

	public BodyTenantIdCFLabel getJavaFXLabelBodyTenantId() {
		if( javafxLabelBodyTenantId == null ) {
			javafxLabelBodyTenantId = new BodyTenantIdCFLabel();
		}
		return( javafxLabelBodyTenantId );
	}

	public void setJavaFXLabelBodyTenantId( BodyTenantIdCFLabel value ) {
		javafxLabelBodyTenantId = value;
	}

	public BodyTenantIdEditor getJavaFXEditorBodyTenantId() {
		if( javafxEditorBodyTenantId == null ) {
			javafxEditorBodyTenantId = new BodyTenantIdEditor();
		}
		return( javafxEditorBodyTenantId );
	}

	public void setJavaFXEditorBodyTenantId( BodyTenantIdEditor value ) {
		javafxEditorBodyTenantId = value;
	}

	public BodyGelCacheIdCFLabel getJavaFXLabelBodyGelCacheId() {
		if( javafxLabelBodyGelCacheId == null ) {
			javafxLabelBodyGelCacheId = new BodyGelCacheIdCFLabel();
		}
		return( javafxLabelBodyGelCacheId );
	}

	public void setJavaFXLabelBodyGelCacheId( BodyGelCacheIdCFLabel value ) {
		javafxLabelBodyGelCacheId = value;
	}

	public BodyGelCacheIdEditor getJavaFXEditorBodyGelCacheId() {
		if( javafxEditorBodyGelCacheId == null ) {
			javafxEditorBodyGelCacheId = new BodyGelCacheIdEditor();
		}
		return( javafxEditorBodyGelCacheId );
	}

	public void setJavaFXEditorBodyGelCacheId( BodyGelCacheIdEditor value ) {
		javafxEditorBodyGelCacheId = value;
	}

	public BodyGelIdCFLabel getJavaFXLabelBodyGelId() {
		if( javafxLabelBodyGelId == null ) {
			javafxLabelBodyGelId = new BodyGelIdCFLabel();
		}
		return( javafxLabelBodyGelId );
	}

	public void setJavaFXLabelBodyGelId( BodyGelIdCFLabel value ) {
		javafxLabelBodyGelId = value;
	}

	public BodyGelIdEditor getJavaFXEditorBodyGelId() {
		if( javafxEditorBodyGelId == null ) {
			javafxEditorBodyGelId = new BodyGelIdEditor();
		}
		return( javafxEditorBodyGelId );
	}

	public void setJavaFXEditorBodyGelId( BodyGelIdEditor value ) {
		javafxEditorBodyGelId = value;
	}

	public GenerateOnceCFLabel getJavaFXLabelGenerateOnce() {
		if( javafxLabelGenerateOnce == null ) {
			javafxLabelGenerateOnce = new GenerateOnceCFLabel();
		}
		return( javafxLabelGenerateOnce );
	}

	public void setJavaFXLabelGenerateOnce( GenerateOnceCFLabel value ) {
		javafxLabelGenerateOnce = value;
	}

	public GenerateOnceEditor getJavaFXEditorGenerateOnce() {
		if( javafxEditorGenerateOnce == null ) {
			javafxEditorGenerateOnce = new GenerateOnceEditor();
		}
		return( javafxEditorGenerateOnce );
	}

	public void setJavaFXEditorGenerateOnce( GenerateOnceEditor value ) {
		javafxEditorGenerateOnce = value;
	}

	public SourceBundleCFLabel getJavaFXLabelSourceBundle() {
		if( javafxLabelSourceBundle == null ) {
			javafxLabelSourceBundle = new SourceBundleCFLabel();
		}
		return( javafxLabelSourceBundle );
	}

	public void setJavaFXLabelSourceBundle( SourceBundleCFLabel value ) {
		javafxLabelSourceBundle = value;
	}

	public SourceBundleEditor getJavaFXEditorSourceBundle() {
		if( javafxEditorSourceBundle == null ) {
			javafxEditorSourceBundle = new SourceBundleEditor();
		}
		return( javafxEditorSourceBundle );
	}

	public void setJavaFXEditorSourceBundle( SourceBundleEditor value ) {
		javafxEditorSourceBundle = value;
	}

	public SourceBundleTenantIdCFLabel getJavaFXLabelSourceBundleTenantId() {
		if( javafxLabelSourceBundleTenantId == null ) {
			javafxLabelSourceBundleTenantId = new SourceBundleTenantIdCFLabel();
		}
		return( javafxLabelSourceBundleTenantId );
	}

	public void setJavaFXLabelSourceBundleTenantId( SourceBundleTenantIdCFLabel value ) {
		javafxLabelSourceBundleTenantId = value;
	}

	public SourceBundleTenantIdEditor getJavaFXEditorSourceBundleTenantId() {
		if( javafxEditorSourceBundleTenantId == null ) {
			javafxEditorSourceBundleTenantId = new SourceBundleTenantIdEditor();
		}
		return( javafxEditorSourceBundleTenantId );
	}

	public void setJavaFXEditorSourceBundleTenantId( SourceBundleTenantIdEditor value ) {
		javafxEditorSourceBundleTenantId = value;
	}

	public SourceBundleGelCacheIdCFLabel getJavaFXLabelSourceBundleGelCacheId() {
		if( javafxLabelSourceBundleGelCacheId == null ) {
			javafxLabelSourceBundleGelCacheId = new SourceBundleGelCacheIdCFLabel();
		}
		return( javafxLabelSourceBundleGelCacheId );
	}

	public void setJavaFXLabelSourceBundleGelCacheId( SourceBundleGelCacheIdCFLabel value ) {
		javafxLabelSourceBundleGelCacheId = value;
	}

	public SourceBundleGelCacheIdEditor getJavaFXEditorSourceBundleGelCacheId() {
		if( javafxEditorSourceBundleGelCacheId == null ) {
			javafxEditorSourceBundleGelCacheId = new SourceBundleGelCacheIdEditor();
		}
		return( javafxEditorSourceBundleGelCacheId );
	}

	public void setJavaFXEditorSourceBundleGelCacheId( SourceBundleGelCacheIdEditor value ) {
		javafxEditorSourceBundleGelCacheId = value;
	}

	public SourceBundleGelIdCFLabel getJavaFXLabelSourceBundleGelId() {
		if( javafxLabelSourceBundleGelId == null ) {
			javafxLabelSourceBundleGelId = new SourceBundleGelIdCFLabel();
		}
		return( javafxLabelSourceBundleGelId );
	}

	public void setJavaFXLabelSourceBundleGelId( SourceBundleGelIdCFLabel value ) {
		javafxLabelSourceBundleGelId = value;
	}

	public SourceBundleGelIdEditor getJavaFXEditorSourceBundleGelId() {
		if( javafxEditorSourceBundleGelId == null ) {
			javafxEditorSourceBundleGelId = new SourceBundleGelIdEditor();
		}
		return( javafxEditorSourceBundleGelId );
	}

	public void setJavaFXEditorSourceBundleGelId( SourceBundleGelIdEditor value ) {
		javafxEditorSourceBundleGelId = value;
	}

	public ModuleNameCFLabel getJavaFXLabelModuleName() {
		if( javafxLabelModuleName == null ) {
			javafxLabelModuleName = new ModuleNameCFLabel();
		}
		return( javafxLabelModuleName );
	}

	public void setJavaFXLabelModuleName( ModuleNameCFLabel value ) {
		javafxLabelModuleName = value;
	}

	public ModuleNameEditor getJavaFXEditorModuleName() {
		if( javafxEditorModuleName == null ) {
			javafxEditorModuleName = new ModuleNameEditor();
		}
		return( javafxEditorModuleName );
	}

	public void setJavaFXEditorModuleName( ModuleNameEditor value ) {
		javafxEditorModuleName = value;
	}

	public ModuleNameTenantIdCFLabel getJavaFXLabelModuleNameTenantId() {
		if( javafxLabelModuleNameTenantId == null ) {
			javafxLabelModuleNameTenantId = new ModuleNameTenantIdCFLabel();
		}
		return( javafxLabelModuleNameTenantId );
	}

	public void setJavaFXLabelModuleNameTenantId( ModuleNameTenantIdCFLabel value ) {
		javafxLabelModuleNameTenantId = value;
	}

	public ModuleNameTenantIdEditor getJavaFXEditorModuleNameTenantId() {
		if( javafxEditorModuleNameTenantId == null ) {
			javafxEditorModuleNameTenantId = new ModuleNameTenantIdEditor();
		}
		return( javafxEditorModuleNameTenantId );
	}

	public void setJavaFXEditorModuleNameTenantId( ModuleNameTenantIdEditor value ) {
		javafxEditorModuleNameTenantId = value;
	}

	public ModuleNameGelCacheIdCFLabel getJavaFXLabelModuleNameGelCacheId() {
		if( javafxLabelModuleNameGelCacheId == null ) {
			javafxLabelModuleNameGelCacheId = new ModuleNameGelCacheIdCFLabel();
		}
		return( javafxLabelModuleNameGelCacheId );
	}

	public void setJavaFXLabelModuleNameGelCacheId( ModuleNameGelCacheIdCFLabel value ) {
		javafxLabelModuleNameGelCacheId = value;
	}

	public ModuleNameGelCacheIdEditor getJavaFXEditorModuleNameGelCacheId() {
		if( javafxEditorModuleNameGelCacheId == null ) {
			javafxEditorModuleNameGelCacheId = new ModuleNameGelCacheIdEditor();
		}
		return( javafxEditorModuleNameGelCacheId );
	}

	public void setJavaFXEditorModuleNameGelCacheId( ModuleNameGelCacheIdEditor value ) {
		javafxEditorModuleNameGelCacheId = value;
	}

	public ModuleNameGelIdCFLabel getJavaFXLabelModuleNameGelId() {
		if( javafxLabelModuleNameGelId == null ) {
			javafxLabelModuleNameGelId = new ModuleNameGelIdCFLabel();
		}
		return( javafxLabelModuleNameGelId );
	}

	public void setJavaFXLabelModuleNameGelId( ModuleNameGelIdCFLabel value ) {
		javafxLabelModuleNameGelId = value;
	}

	public ModuleNameGelIdEditor getJavaFXEditorModuleNameGelId() {
		if( javafxEditorModuleNameGelId == null ) {
			javafxEditorModuleNameGelId = new ModuleNameGelIdEditor();
		}
		return( javafxEditorModuleNameGelId );
	}

	public void setJavaFXEditorModuleNameGelId( ModuleNameGelIdEditor value ) {
		javafxEditorModuleNameGelId = value;
	}

	public BasePackageNameCFLabel getJavaFXLabelBasePackageName() {
		if( javafxLabelBasePackageName == null ) {
			javafxLabelBasePackageName = new BasePackageNameCFLabel();
		}
		return( javafxLabelBasePackageName );
	}

	public void setJavaFXLabelBasePackageName( BasePackageNameCFLabel value ) {
		javafxLabelBasePackageName = value;
	}

	public BasePackageNameEditor getJavaFXEditorBasePackageName() {
		if( javafxEditorBasePackageName == null ) {
			javafxEditorBasePackageName = new BasePackageNameEditor();
		}
		return( javafxEditorBasePackageName );
	}

	public void setJavaFXEditorBasePackageName( BasePackageNameEditor value ) {
		javafxEditorBasePackageName = value;
	}

	public BasePackageTenantIdCFLabel getJavaFXLabelBasePackageTenantId() {
		if( javafxLabelBasePackageTenantId == null ) {
			javafxLabelBasePackageTenantId = new BasePackageTenantIdCFLabel();
		}
		return( javafxLabelBasePackageTenantId );
	}

	public void setJavaFXLabelBasePackageTenantId( BasePackageTenantIdCFLabel value ) {
		javafxLabelBasePackageTenantId = value;
	}

	public BasePackageTenantIdEditor getJavaFXEditorBasePackageTenantId() {
		if( javafxEditorBasePackageTenantId == null ) {
			javafxEditorBasePackageTenantId = new BasePackageTenantIdEditor();
		}
		return( javafxEditorBasePackageTenantId );
	}

	public void setJavaFXEditorBasePackageTenantId( BasePackageTenantIdEditor value ) {
		javafxEditorBasePackageTenantId = value;
	}

	public BasePackageGelCacheIdCFLabel getJavaFXLabelBasePackageGelCacheId() {
		if( javafxLabelBasePackageGelCacheId == null ) {
			javafxLabelBasePackageGelCacheId = new BasePackageGelCacheIdCFLabel();
		}
		return( javafxLabelBasePackageGelCacheId );
	}

	public void setJavaFXLabelBasePackageGelCacheId( BasePackageGelCacheIdCFLabel value ) {
		javafxLabelBasePackageGelCacheId = value;
	}

	public BasePackageGelCacheIdEditor getJavaFXEditorBasePackageGelCacheId() {
		if( javafxEditorBasePackageGelCacheId == null ) {
			javafxEditorBasePackageGelCacheId = new BasePackageGelCacheIdEditor();
		}
		return( javafxEditorBasePackageGelCacheId );
	}

	public void setJavaFXEditorBasePackageGelCacheId( BasePackageGelCacheIdEditor value ) {
		javafxEditorBasePackageGelCacheId = value;
	}

	public BasePackageGelIdCFLabel getJavaFXLabelBasePackageGelId() {
		if( javafxLabelBasePackageGelId == null ) {
			javafxLabelBasePackageGelId = new BasePackageGelIdCFLabel();
		}
		return( javafxLabelBasePackageGelId );
	}

	public void setJavaFXLabelBasePackageGelId( BasePackageGelIdCFLabel value ) {
		javafxLabelBasePackageGelId = value;
	}

	public BasePackageGelIdEditor getJavaFXEditorBasePackageGelId() {
		if( javafxEditorBasePackageGelId == null ) {
			javafxEditorBasePackageGelId = new BasePackageGelIdEditor();
		}
		return( javafxEditorBasePackageGelId );
	}

	public void setJavaFXEditorBasePackageGelId( BasePackageGelIdEditor value ) {
		javafxEditorBasePackageGelId = value;
	}

	public SubPackageNameCFLabel getJavaFXLabelSubPackageName() {
		if( javafxLabelSubPackageName == null ) {
			javafxLabelSubPackageName = new SubPackageNameCFLabel();
		}
		return( javafxLabelSubPackageName );
	}

	public void setJavaFXLabelSubPackageName( SubPackageNameCFLabel value ) {
		javafxLabelSubPackageName = value;
	}

	public SubPackageNameEditor getJavaFXEditorSubPackageName() {
		if( javafxEditorSubPackageName == null ) {
			javafxEditorSubPackageName = new SubPackageNameEditor();
		}
		return( javafxEditorSubPackageName );
	}

	public void setJavaFXEditorSubPackageName( SubPackageNameEditor value ) {
		javafxEditorSubPackageName = value;
	}

	public SubPackageTenantIdCFLabel getJavaFXLabelSubPackageTenantId() {
		if( javafxLabelSubPackageTenantId == null ) {
			javafxLabelSubPackageTenantId = new SubPackageTenantIdCFLabel();
		}
		return( javafxLabelSubPackageTenantId );
	}

	public void setJavaFXLabelSubPackageTenantId( SubPackageTenantIdCFLabel value ) {
		javafxLabelSubPackageTenantId = value;
	}

	public SubPackageTenantIdEditor getJavaFXEditorSubPackageTenantId() {
		if( javafxEditorSubPackageTenantId == null ) {
			javafxEditorSubPackageTenantId = new SubPackageTenantIdEditor();
		}
		return( javafxEditorSubPackageTenantId );
	}

	public void setJavaFXEditorSubPackageTenantId( SubPackageTenantIdEditor value ) {
		javafxEditorSubPackageTenantId = value;
	}

	public SubPackageGelCacheIdCFLabel getJavaFXLabelSubPackageGelCacheId() {
		if( javafxLabelSubPackageGelCacheId == null ) {
			javafxLabelSubPackageGelCacheId = new SubPackageGelCacheIdCFLabel();
		}
		return( javafxLabelSubPackageGelCacheId );
	}

	public void setJavaFXLabelSubPackageGelCacheId( SubPackageGelCacheIdCFLabel value ) {
		javafxLabelSubPackageGelCacheId = value;
	}

	public SubPackageGelCacheIdEditor getJavaFXEditorSubPackageGelCacheId() {
		if( javafxEditorSubPackageGelCacheId == null ) {
			javafxEditorSubPackageGelCacheId = new SubPackageGelCacheIdEditor();
		}
		return( javafxEditorSubPackageGelCacheId );
	}

	public void setJavaFXEditorSubPackageGelCacheId( SubPackageGelCacheIdEditor value ) {
		javafxEditorSubPackageGelCacheId = value;
	}

	public SubPackageGelIdCFLabel getJavaFXLabelSubPackageGelId() {
		if( javafxLabelSubPackageGelId == null ) {
			javafxLabelSubPackageGelId = new SubPackageGelIdCFLabel();
		}
		return( javafxLabelSubPackageGelId );
	}

	public void setJavaFXLabelSubPackageGelId( SubPackageGelIdCFLabel value ) {
		javafxLabelSubPackageGelId = value;
	}

	public SubPackageGelIdEditor getJavaFXEditorSubPackageGelId() {
		if( javafxEditorSubPackageGelId == null ) {
			javafxEditorSubPackageGelId = new SubPackageGelIdEditor();
		}
		return( javafxEditorSubPackageGelId );
	}

	public void setJavaFXEditorSubPackageGelId( SubPackageGelIdEditor value ) {
		javafxEditorSubPackageGelId = value;
	}

	public ExpansionClassNameCFLabel getJavaFXLabelExpansionClassName() {
		if( javafxLabelExpansionClassName == null ) {
			javafxLabelExpansionClassName = new ExpansionClassNameCFLabel();
		}
		return( javafxLabelExpansionClassName );
	}

	public void setJavaFXLabelExpansionClassName( ExpansionClassNameCFLabel value ) {
		javafxLabelExpansionClassName = value;
	}

	public ExpansionClassNameEditor getJavaFXEditorExpansionClassName() {
		if( javafxEditorExpansionClassName == null ) {
			javafxEditorExpansionClassName = new ExpansionClassNameEditor();
		}
		return( javafxEditorExpansionClassName );
	}

	public void setJavaFXEditorExpansionClassName( ExpansionClassNameEditor value ) {
		javafxEditorExpansionClassName = value;
	}

	public ExpansionClassNameTenantIdCFLabel getJavaFXLabelExpansionClassNameTenantId() {
		if( javafxLabelExpansionClassNameTenantId == null ) {
			javafxLabelExpansionClassNameTenantId = new ExpansionClassNameTenantIdCFLabel();
		}
		return( javafxLabelExpansionClassNameTenantId );
	}

	public void setJavaFXLabelExpansionClassNameTenantId( ExpansionClassNameTenantIdCFLabel value ) {
		javafxLabelExpansionClassNameTenantId = value;
	}

	public ExpansionClassNameTenantIdEditor getJavaFXEditorExpansionClassNameTenantId() {
		if( javafxEditorExpansionClassNameTenantId == null ) {
			javafxEditorExpansionClassNameTenantId = new ExpansionClassNameTenantIdEditor();
		}
		return( javafxEditorExpansionClassNameTenantId );
	}

	public void setJavaFXEditorExpansionClassNameTenantId( ExpansionClassNameTenantIdEditor value ) {
		javafxEditorExpansionClassNameTenantId = value;
	}

	public ExpansionClassNameGelCacheIdCFLabel getJavaFXLabelExpansionClassNameGelCacheId() {
		if( javafxLabelExpansionClassNameGelCacheId == null ) {
			javafxLabelExpansionClassNameGelCacheId = new ExpansionClassNameGelCacheIdCFLabel();
		}
		return( javafxLabelExpansionClassNameGelCacheId );
	}

	public void setJavaFXLabelExpansionClassNameGelCacheId( ExpansionClassNameGelCacheIdCFLabel value ) {
		javafxLabelExpansionClassNameGelCacheId = value;
	}

	public ExpansionClassNameGelCacheIdEditor getJavaFXEditorExpansionClassNameGelCacheId() {
		if( javafxEditorExpansionClassNameGelCacheId == null ) {
			javafxEditorExpansionClassNameGelCacheId = new ExpansionClassNameGelCacheIdEditor();
		}
		return( javafxEditorExpansionClassNameGelCacheId );
	}

	public void setJavaFXEditorExpansionClassNameGelCacheId( ExpansionClassNameGelCacheIdEditor value ) {
		javafxEditorExpansionClassNameGelCacheId = value;
	}

	public ExpansionClassNameGelIdCFLabel getJavaFXLabelExpansionClassNameGelId() {
		if( javafxLabelExpansionClassNameGelId == null ) {
			javafxLabelExpansionClassNameGelId = new ExpansionClassNameGelIdCFLabel();
		}
		return( javafxLabelExpansionClassNameGelId );
	}

	public void setJavaFXLabelExpansionClassNameGelId( ExpansionClassNameGelIdCFLabel value ) {
		javafxLabelExpansionClassNameGelId = value;
	}

	public ExpansionClassNameGelIdEditor getJavaFXEditorExpansionClassNameGelId() {
		if( javafxEditorExpansionClassNameGelId == null ) {
			javafxEditorExpansionClassNameGelId = new ExpansionClassNameGelIdEditor();
		}
		return( javafxEditorExpansionClassNameGelId );
	}

	public void setJavaFXEditorExpansionClassNameGelId( ExpansionClassNameGelIdEditor value ) {
		javafxEditorExpansionClassNameGelId = value;
	}

	public ExpansionKeyNameCFLabel getJavaFXLabelExpansionKeyName() {
		if( javafxLabelExpansionKeyName == null ) {
			javafxLabelExpansionKeyName = new ExpansionKeyNameCFLabel();
		}
		return( javafxLabelExpansionKeyName );
	}

	public void setJavaFXLabelExpansionKeyName( ExpansionKeyNameCFLabel value ) {
		javafxLabelExpansionKeyName = value;
	}

	public ExpansionKeyNameEditor getJavaFXEditorExpansionKeyName() {
		if( javafxEditorExpansionKeyName == null ) {
			javafxEditorExpansionKeyName = new ExpansionKeyNameEditor();
		}
		return( javafxEditorExpansionKeyName );
	}

	public void setJavaFXEditorExpansionKeyName( ExpansionKeyNameEditor value ) {
		javafxEditorExpansionKeyName = value;
	}

	public ExpansionKeyNameTenantIdCFLabel getJavaFXLabelExpansionKeyNameTenantId() {
		if( javafxLabelExpansionKeyNameTenantId == null ) {
			javafxLabelExpansionKeyNameTenantId = new ExpansionKeyNameTenantIdCFLabel();
		}
		return( javafxLabelExpansionKeyNameTenantId );
	}

	public void setJavaFXLabelExpansionKeyNameTenantId( ExpansionKeyNameTenantIdCFLabel value ) {
		javafxLabelExpansionKeyNameTenantId = value;
	}

	public ExpansionKeyNameTenantIdEditor getJavaFXEditorExpansionKeyNameTenantId() {
		if( javafxEditorExpansionKeyNameTenantId == null ) {
			javafxEditorExpansionKeyNameTenantId = new ExpansionKeyNameTenantIdEditor();
		}
		return( javafxEditorExpansionKeyNameTenantId );
	}

	public void setJavaFXEditorExpansionKeyNameTenantId( ExpansionKeyNameTenantIdEditor value ) {
		javafxEditorExpansionKeyNameTenantId = value;
	}

	public ExpansionKeyNameGelCacheIdCFLabel getJavaFXLabelExpansionKeyNameGelCacheId() {
		if( javafxLabelExpansionKeyNameGelCacheId == null ) {
			javafxLabelExpansionKeyNameGelCacheId = new ExpansionKeyNameGelCacheIdCFLabel();
		}
		return( javafxLabelExpansionKeyNameGelCacheId );
	}

	public void setJavaFXLabelExpansionKeyNameGelCacheId( ExpansionKeyNameGelCacheIdCFLabel value ) {
		javafxLabelExpansionKeyNameGelCacheId = value;
	}

	public ExpansionKeyNameGelCacheIdEditor getJavaFXEditorExpansionKeyNameGelCacheId() {
		if( javafxEditorExpansionKeyNameGelCacheId == null ) {
			javafxEditorExpansionKeyNameGelCacheId = new ExpansionKeyNameGelCacheIdEditor();
		}
		return( javafxEditorExpansionKeyNameGelCacheId );
	}

	public void setJavaFXEditorExpansionKeyNameGelCacheId( ExpansionKeyNameGelCacheIdEditor value ) {
		javafxEditorExpansionKeyNameGelCacheId = value;
	}

	public ExpansionKeyNameGelIdCFLabel getJavaFXLabelExpansionKeyNameGelId() {
		if( javafxLabelExpansionKeyNameGelId == null ) {
			javafxLabelExpansionKeyNameGelId = new ExpansionKeyNameGelIdCFLabel();
		}
		return( javafxLabelExpansionKeyNameGelId );
	}

	public void setJavaFXLabelExpansionKeyNameGelId( ExpansionKeyNameGelIdCFLabel value ) {
		javafxLabelExpansionKeyNameGelId = value;
	}

	public ExpansionKeyNameGelIdEditor getJavaFXEditorExpansionKeyNameGelId() {
		if( javafxEditorExpansionKeyNameGelId == null ) {
			javafxEditorExpansionKeyNameGelId = new ExpansionKeyNameGelIdEditor();
		}
		return( javafxEditorExpansionKeyNameGelId );
	}

	public void setJavaFXEditorExpansionKeyNameGelId( ExpansionKeyNameGelIdEditor value ) {
		javafxEditorExpansionKeyNameGelId = value;
	}

	public ExpansionFileNameCFLabel getJavaFXLabelExpansionFileName() {
		if( javafxLabelExpansionFileName == null ) {
			javafxLabelExpansionFileName = new ExpansionFileNameCFLabel();
		}
		return( javafxLabelExpansionFileName );
	}

	public void setJavaFXLabelExpansionFileName( ExpansionFileNameCFLabel value ) {
		javafxLabelExpansionFileName = value;
	}

	public ExpansionFileNameEditor getJavaFXEditorExpansionFileName() {
		if( javafxEditorExpansionFileName == null ) {
			javafxEditorExpansionFileName = new ExpansionFileNameEditor();
		}
		return( javafxEditorExpansionFileName );
	}

	public void setJavaFXEditorExpansionFileName( ExpansionFileNameEditor value ) {
		javafxEditorExpansionFileName = value;
	}

	public ExpansionFileNameTenantIdCFLabel getJavaFXLabelExpansionFileNameTenantId() {
		if( javafxLabelExpansionFileNameTenantId == null ) {
			javafxLabelExpansionFileNameTenantId = new ExpansionFileNameTenantIdCFLabel();
		}
		return( javafxLabelExpansionFileNameTenantId );
	}

	public void setJavaFXLabelExpansionFileNameTenantId( ExpansionFileNameTenantIdCFLabel value ) {
		javafxLabelExpansionFileNameTenantId = value;
	}

	public ExpansionFileNameTenantIdEditor getJavaFXEditorExpansionFileNameTenantId() {
		if( javafxEditorExpansionFileNameTenantId == null ) {
			javafxEditorExpansionFileNameTenantId = new ExpansionFileNameTenantIdEditor();
		}
		return( javafxEditorExpansionFileNameTenantId );
	}

	public void setJavaFXEditorExpansionFileNameTenantId( ExpansionFileNameTenantIdEditor value ) {
		javafxEditorExpansionFileNameTenantId = value;
	}

	public ExpansionFileNameGelCacheIdCFLabel getJavaFXLabelExpansionFileNameGelCacheId() {
		if( javafxLabelExpansionFileNameGelCacheId == null ) {
			javafxLabelExpansionFileNameGelCacheId = new ExpansionFileNameGelCacheIdCFLabel();
		}
		return( javafxLabelExpansionFileNameGelCacheId );
	}

	public void setJavaFXLabelExpansionFileNameGelCacheId( ExpansionFileNameGelCacheIdCFLabel value ) {
		javafxLabelExpansionFileNameGelCacheId = value;
	}

	public ExpansionFileNameGelCacheIdEditor getJavaFXEditorExpansionFileNameGelCacheId() {
		if( javafxEditorExpansionFileNameGelCacheId == null ) {
			javafxEditorExpansionFileNameGelCacheId = new ExpansionFileNameGelCacheIdEditor();
		}
		return( javafxEditorExpansionFileNameGelCacheId );
	}

	public void setJavaFXEditorExpansionFileNameGelCacheId( ExpansionFileNameGelCacheIdEditor value ) {
		javafxEditorExpansionFileNameGelCacheId = value;
	}

	public ExpansionFileNameGelIdCFLabel getJavaFXLabelExpansionFileNameGelId() {
		if( javafxLabelExpansionFileNameGelId == null ) {
			javafxLabelExpansionFileNameGelId = new ExpansionFileNameGelIdCFLabel();
		}
		return( javafxLabelExpansionFileNameGelId );
	}

	public void setJavaFXLabelExpansionFileNameGelId( ExpansionFileNameGelIdCFLabel value ) {
		javafxLabelExpansionFileNameGelId = value;
	}

	public ExpansionFileNameGelIdEditor getJavaFXEditorExpansionFileNameGelId() {
		if( javafxEditorExpansionFileNameGelId == null ) {
			javafxEditorExpansionFileNameGelId = new ExpansionFileNameGelIdEditor();
		}
		return( javafxEditorExpansionFileNameGelId );
	}

	public void setJavaFXEditorExpansionFileNameGelId( ExpansionFileNameGelIdEditor value ) {
		javafxEditorExpansionFileNameGelId = value;
	}

	public void populateFields()
	{
		IGiKbGenFileObj popObj = getEffJavaFXFocus();
		if( getPaneMode() == CFPane.PaneMode.Unknown ) {
			popObj = null;
		}
		if( popObj == null ) {
			javafxLookupRuleTypeObj = null;
		}
		else {
			javafxLookupRuleTypeObj = (IGiKbRuleTypeObj)popObj.getRequiredLookupRuleType( javafxIsInitializing );
		}
		if( javafxReferenceLookupRuleType != null ) {
			javafxReferenceLookupRuleType.setReferencedObject( javafxLookupRuleTypeObj );
		}

		if( popObj == null ) {
			javafxLookupToolSetObj = null;
		}
		else {
			javafxLookupToolSetObj = (IGiKbToolSetObj)popObj.getRequiredLookupToolSet( javafxIsInitializing );
		}
		if( javafxReferenceLookupToolSet != null ) {
			javafxReferenceLookupToolSet.setReferencedObject( javafxLookupToolSetObj );
		}

		if( popObj == null ) {
			javafxLookupScopeDefObj = null;
		}
		else {
			javafxLookupScopeDefObj = (IGiKbDefClassObj)popObj.getOptionalLookupScopeDef( javafxIsInitializing );
		}
		if( javafxReferenceLookupScopeDef != null ) {
			javafxReferenceLookupScopeDef.setReferencedObject( javafxLookupScopeDefObj );
		}

		if( popObj == null ) {
			javafxLookupGenDefObj = null;
		}
		else {
			javafxLookupGenDefObj = (IGiKbDefClassObj)popObj.getRequiredLookupGenDef( javafxIsInitializing );
		}
		if( javafxReferenceLookupGenDef != null ) {
			javafxReferenceLookupGenDef.setReferencedObject( javafxLookupGenDefObj );
		}

		if( popObj == null ) {
			javafxLookupProbeObj = null;
		}
		else {
			javafxLookupProbeObj = (IGiKbGenItemObj)popObj.getOptionalLookupProbe( javafxIsInitializing );
		}
		if( javafxReferenceLookupProbe != null ) {
			javafxReferenceLookupProbe.setReferencedObject( javafxLookupProbeObj );
		}

		if( popObj == null ) {
			getJavaFXEditorItemId().setInt64Value( null );
		}
		else {
			getJavaFXEditorItemId().setInt64Value( popObj.getRequiredItemId() );
		}

		if( popObj == null ) {
			getJavaFXEditorName().setStringValue( null );
		}
		else {
			getJavaFXEditorName().setStringValue( popObj.getRequiredName() );
		}

		if( popObj == null ) {
			getJavaFXEditorGelExecutableTenantId().setInt64Value( null );
		}
		else {
			getJavaFXEditorGelExecutableTenantId().setInt64Value( popObj.getOptionalGelExecutableTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorGelExecutableGelCacheId().setInt64Value( null );
		}
		else {
			getJavaFXEditorGelExecutableGelCacheId().setInt64Value( popObj.getOptionalGelExecutableGelCacheId() );
		}

		if( popObj == null ) {
			getJavaFXEditorGelExecutableId().setInt64Value( null );
		}
		else {
			getJavaFXEditorGelExecutableId().setInt64Value( popObj.getOptionalGelExecutableId() );
		}

		if( popObj == null ) {
			getJavaFXEditorDefinedNear().setStringValue( null );
		}
		else {
			getJavaFXEditorDefinedNear().setStringValue( popObj.getRequiredDefinedNear() );
		}

		if( popObj == null ) {
			getJavaFXEditorBody().setTextValue( null );
		}
		else {
			getJavaFXEditorBody().setTextValue( popObj.getRequiredBody() );
		}

		if( popObj == null ) {
			getJavaFXEditorBodyTenantId().setInt64Value( null );
		}
		else {
			getJavaFXEditorBodyTenantId().setInt64Value( popObj.getOptionalBodyTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorBodyGelCacheId().setInt64Value( null );
		}
		else {
			getJavaFXEditorBodyGelCacheId().setInt64Value( popObj.getOptionalBodyGelCacheId() );
		}

		if( popObj == null ) {
			getJavaFXEditorBodyGelId().setInt64Value( null );
		}
		else {
			getJavaFXEditorBodyGelId().setInt64Value( popObj.getOptionalBodyGelId() );
		}

		if( popObj == null ) {
			getJavaFXEditorGenerateOnce().setStringValue( null );
		}
		else {
			getJavaFXEditorGenerateOnce().setStringValue( popObj.getOptionalGenerateOnce() );
		}

		if( popObj == null ) {
			getJavaFXEditorSourceBundle().setStringValue( null );
		}
		else {
			getJavaFXEditorSourceBundle().setStringValue( popObj.getOptionalSourceBundle() );
		}

		if( popObj == null ) {
			getJavaFXEditorSourceBundleTenantId().setInt64Value( null );
		}
		else {
			getJavaFXEditorSourceBundleTenantId().setInt64Value( popObj.getOptionalSourceBundleTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorSourceBundleGelCacheId().setInt64Value( null );
		}
		else {
			getJavaFXEditorSourceBundleGelCacheId().setInt64Value( popObj.getOptionalSourceBundleGelCacheId() );
		}

		if( popObj == null ) {
			getJavaFXEditorSourceBundleGelId().setInt64Value( null );
		}
		else {
			getJavaFXEditorSourceBundleGelId().setInt64Value( popObj.getOptionalSourceBundleGelId() );
		}

		if( popObj == null ) {
			getJavaFXEditorModuleName().setStringValue( null );
		}
		else {
			getJavaFXEditorModuleName().setStringValue( popObj.getOptionalModuleName() );
		}

		if( popObj == null ) {
			getJavaFXEditorModuleNameTenantId().setInt64Value( null );
		}
		else {
			getJavaFXEditorModuleNameTenantId().setInt64Value( popObj.getOptionalModuleNameTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorModuleNameGelCacheId().setInt64Value( null );
		}
		else {
			getJavaFXEditorModuleNameGelCacheId().setInt64Value( popObj.getOptionalModuleNameGelCacheId() );
		}

		if( popObj == null ) {
			getJavaFXEditorModuleNameGelId().setInt64Value( null );
		}
		else {
			getJavaFXEditorModuleNameGelId().setInt64Value( popObj.getOptionalModuleNameGelId() );
		}

		if( popObj == null ) {
			getJavaFXEditorBasePackageName().setStringValue( null );
		}
		else {
			getJavaFXEditorBasePackageName().setStringValue( popObj.getOptionalBasePackageName() );
		}

		if( popObj == null ) {
			getJavaFXEditorBasePackageTenantId().setInt64Value( null );
		}
		else {
			getJavaFXEditorBasePackageTenantId().setInt64Value( popObj.getOptionalBasePackageTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorBasePackageGelCacheId().setInt64Value( null );
		}
		else {
			getJavaFXEditorBasePackageGelCacheId().setInt64Value( popObj.getOptionalBasePackageGelCacheId() );
		}

		if( popObj == null ) {
			getJavaFXEditorBasePackageGelId().setInt64Value( null );
		}
		else {
			getJavaFXEditorBasePackageGelId().setInt64Value( popObj.getOptionalBasePackageGelId() );
		}

		if( popObj == null ) {
			getJavaFXEditorSubPackageName().setStringValue( null );
		}
		else {
			getJavaFXEditorSubPackageName().setStringValue( popObj.getOptionalSubPackageName() );
		}

		if( popObj == null ) {
			getJavaFXEditorSubPackageTenantId().setInt64Value( null );
		}
		else {
			getJavaFXEditorSubPackageTenantId().setInt64Value( popObj.getOptionalSubPackageTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorSubPackageGelCacheId().setInt64Value( null );
		}
		else {
			getJavaFXEditorSubPackageGelCacheId().setInt64Value( popObj.getOptionalSubPackageGelCacheId() );
		}

		if( popObj == null ) {
			getJavaFXEditorSubPackageGelId().setInt64Value( null );
		}
		else {
			getJavaFXEditorSubPackageGelId().setInt64Value( popObj.getOptionalSubPackageGelId() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionClassName().setStringValue( null );
		}
		else {
			getJavaFXEditorExpansionClassName().setStringValue( popObj.getOptionalExpansionClassName() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionClassNameTenantId().setInt64Value( null );
		}
		else {
			getJavaFXEditorExpansionClassNameTenantId().setInt64Value( popObj.getOptionalExpansionClassNameTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionClassNameGelCacheId().setInt64Value( null );
		}
		else {
			getJavaFXEditorExpansionClassNameGelCacheId().setInt64Value( popObj.getOptionalExpansionClassNameGelCacheId() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionClassNameGelId().setInt64Value( null );
		}
		else {
			getJavaFXEditorExpansionClassNameGelId().setInt64Value( popObj.getOptionalExpansionClassNameGelId() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionKeyName().setStringValue( null );
		}
		else {
			getJavaFXEditorExpansionKeyName().setStringValue( popObj.getOptionalExpansionKeyName() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionKeyNameTenantId().setInt64Value( null );
		}
		else {
			getJavaFXEditorExpansionKeyNameTenantId().setInt64Value( popObj.getOptionalExpansionKeyNameTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionKeyNameGelCacheId().setInt64Value( null );
		}
		else {
			getJavaFXEditorExpansionKeyNameGelCacheId().setInt64Value( popObj.getOptionalExpansionKeyNameGelCacheId() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionKeyNameGelId().setInt64Value( null );
		}
		else {
			getJavaFXEditorExpansionKeyNameGelId().setInt64Value( popObj.getOptionalExpansionKeyNameGelId() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionFileName().setStringValue( null );
		}
		else {
			getJavaFXEditorExpansionFileName().setStringValue( popObj.getOptionalExpansionFileName() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionFileNameTenantId().setInt64Value( null );
		}
		else {
			getJavaFXEditorExpansionFileNameTenantId().setInt64Value( popObj.getOptionalExpansionFileNameTenantId() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionFileNameGelCacheId().setInt64Value( null );
		}
		else {
			getJavaFXEditorExpansionFileNameGelCacheId().setInt64Value( popObj.getOptionalExpansionFileNameGelCacheId() );
		}

		if( popObj == null ) {
			getJavaFXEditorExpansionFileNameGelId().setInt64Value( null );
		}
		else {
			getJavaFXEditorExpansionFileNameGelId().setInt64Value( popObj.getOptionalExpansionFileNameGelId() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbGenFileObj focus = getJavaFXFocusAsGenFile();
		IGiKbGenFileEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbGenFileEditObj)(focus.getEdit());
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

		javafxLookupRuleTypeObj = (IGiKbRuleTypeObj)( javafxReferenceLookupRuleType.getReferencedObject() );
		editObj.setRequiredLookupRuleType( javafxLookupRuleTypeObj );

		javafxLookupToolSetObj = (IGiKbToolSetObj)( javafxReferenceLookupToolSet.getReferencedObject() );
		editObj.setRequiredLookupToolSet( javafxLookupToolSetObj );

		javafxLookupScopeDefObj = (IGiKbDefClassObj)( javafxReferenceLookupScopeDef.getReferencedObject() );
		editObj.setOptionalLookupScopeDef( javafxLookupScopeDefObj );

		javafxLookupGenDefObj = (IGiKbDefClassObj)( javafxReferenceLookupGenDef.getReferencedObject() );
		editObj.setRequiredLookupGenDef( javafxLookupGenDefObj );

		javafxLookupProbeObj = (IGiKbGenItemObj)( javafxReferenceLookupProbe.getReferencedObject() );
		editObj.setOptionalLookupProbe( javafxLookupProbeObj );

		if( getJavaFXEditorName().getStringValue() == null ) {
			editObj.setRequiredName( "" );
		}
		else {
			editObj.setRequiredName( getJavaFXEditorName().getStringValue() );
		}

		editObj.setOptionalGelExecutableTenantId( getJavaFXEditorGelExecutableTenantId().getInt64Value() );

		editObj.setOptionalGelExecutableGelCacheId( getJavaFXEditorGelExecutableGelCacheId().getInt64Value() );

		editObj.setOptionalGelExecutableId( getJavaFXEditorGelExecutableId().getInt64Value() );

		if( getJavaFXEditorDefinedNear().getStringValue() == null ) {
			editObj.setRequiredDefinedNear( "" );
		}
		else {
			editObj.setRequiredDefinedNear( getJavaFXEditorDefinedNear().getStringValue() );
		}

		if( getJavaFXEditorBody().getTextValue() == null ) {
			editObj.setRequiredBody( "" );
		}
		else {
			editObj.setRequiredBody( getJavaFXEditorBody().getTextValue() );
		}

		editObj.setOptionalBodyTenantId( getJavaFXEditorBodyTenantId().getInt64Value() );

		editObj.setOptionalBodyGelCacheId( getJavaFXEditorBodyGelCacheId().getInt64Value() );

		editObj.setOptionalBodyGelId( getJavaFXEditorBodyGelId().getInt64Value() );

		if( ( getJavaFXEditorGenerateOnce().getStringValue() != null ) && ( getJavaFXEditorGenerateOnce().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalGenerateOnce( null );
		}
		else {
			editObj.setOptionalGenerateOnce( getJavaFXEditorGenerateOnce().getStringValue() );
		}

		if( ( getJavaFXEditorSourceBundle().getStringValue() != null ) && ( getJavaFXEditorSourceBundle().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalSourceBundle( null );
		}
		else {
			editObj.setOptionalSourceBundle( getJavaFXEditorSourceBundle().getStringValue() );
		}

		editObj.setOptionalSourceBundleTenantId( getJavaFXEditorSourceBundleTenantId().getInt64Value() );

		editObj.setOptionalSourceBundleGelCacheId( getJavaFXEditorSourceBundleGelCacheId().getInt64Value() );

		editObj.setOptionalSourceBundleGelId( getJavaFXEditorSourceBundleGelId().getInt64Value() );

		if( ( getJavaFXEditorModuleName().getStringValue() != null ) && ( getJavaFXEditorModuleName().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalModuleName( null );
		}
		else {
			editObj.setOptionalModuleName( getJavaFXEditorModuleName().getStringValue() );
		}

		editObj.setOptionalModuleNameTenantId( getJavaFXEditorModuleNameTenantId().getInt64Value() );

		editObj.setOptionalModuleNameGelCacheId( getJavaFXEditorModuleNameGelCacheId().getInt64Value() );

		editObj.setOptionalModuleNameGelId( getJavaFXEditorModuleNameGelId().getInt64Value() );

		if( ( getJavaFXEditorBasePackageName().getStringValue() != null ) && ( getJavaFXEditorBasePackageName().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalBasePackageName( null );
		}
		else {
			editObj.setOptionalBasePackageName( getJavaFXEditorBasePackageName().getStringValue() );
		}

		editObj.setOptionalBasePackageTenantId( getJavaFXEditorBasePackageTenantId().getInt64Value() );

		editObj.setOptionalBasePackageGelCacheId( getJavaFXEditorBasePackageGelCacheId().getInt64Value() );

		editObj.setOptionalBasePackageGelId( getJavaFXEditorBasePackageGelId().getInt64Value() );

		if( ( getJavaFXEditorSubPackageName().getStringValue() != null ) && ( getJavaFXEditorSubPackageName().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalSubPackageName( null );
		}
		else {
			editObj.setOptionalSubPackageName( getJavaFXEditorSubPackageName().getStringValue() );
		}

		editObj.setOptionalSubPackageTenantId( getJavaFXEditorSubPackageTenantId().getInt64Value() );

		editObj.setOptionalSubPackageGelCacheId( getJavaFXEditorSubPackageGelCacheId().getInt64Value() );

		editObj.setOptionalSubPackageGelId( getJavaFXEditorSubPackageGelId().getInt64Value() );

		if( ( getJavaFXEditorExpansionClassName().getStringValue() != null ) && ( getJavaFXEditorExpansionClassName().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpansionClassName( null );
		}
		else {
			editObj.setOptionalExpansionClassName( getJavaFXEditorExpansionClassName().getStringValue() );
		}

		editObj.setOptionalExpansionClassNameTenantId( getJavaFXEditorExpansionClassNameTenantId().getInt64Value() );

		editObj.setOptionalExpansionClassNameGelCacheId( getJavaFXEditorExpansionClassNameGelCacheId().getInt64Value() );

		editObj.setOptionalExpansionClassNameGelId( getJavaFXEditorExpansionClassNameGelId().getInt64Value() );

		if( ( getJavaFXEditorExpansionKeyName().getStringValue() != null ) && ( getJavaFXEditorExpansionKeyName().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpansionKeyName( null );
		}
		else {
			editObj.setOptionalExpansionKeyName( getJavaFXEditorExpansionKeyName().getStringValue() );
		}

		editObj.setOptionalExpansionKeyNameTenantId( getJavaFXEditorExpansionKeyNameTenantId().getInt64Value() );

		editObj.setOptionalExpansionKeyNameGelCacheId( getJavaFXEditorExpansionKeyNameGelCacheId().getInt64Value() );

		editObj.setOptionalExpansionKeyNameGelId( getJavaFXEditorExpansionKeyNameGelId().getInt64Value() );

		if( ( getJavaFXEditorExpansionFileName().getStringValue() != null ) && ( getJavaFXEditorExpansionFileName().getStringValue().length() <= 0 ) ) {
			editObj.setOptionalExpansionFileName( null );
		}
		else {
			editObj.setOptionalExpansionFileName( getJavaFXEditorExpansionFileName().getStringValue() );
		}

		editObj.setOptionalExpansionFileNameTenantId( getJavaFXEditorExpansionFileNameTenantId().getInt64Value() );

		editObj.setOptionalExpansionFileNameGelCacheId( getJavaFXEditorExpansionFileNameGelCacheId().getInt64Value() );

		editObj.setOptionalExpansionFileNameGelId( getJavaFXEditorExpansionFileNameGelId().getInt64Value() );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbGenFileObj focus = getJavaFXFocusAsGenFile();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbGenFileEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbGenFileEditObj)focus.getEdit();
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
								editObj = (IGiKbGenFileEditObj)focus.beginEdit();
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
							editObj = (IGiKbGenFileEditObj)focus.beginEdit();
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
							editObj = (IGiKbGenFileEditObj)focus.beginEdit();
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
							editObj = (IGiKbGenFileEditObj)focus.beginEdit();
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
						focus = (IGiKbGenFileObj)editObj.create();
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
								editObj = (IGiKbGenFileEditObj)focus.beginEdit();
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
								editObj = (IGiKbGenFileEditObj)focus.beginEdit();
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
							editObj = (IGiKbGenFileEditObj)focus.beginEdit();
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
			IGiKbGenFileObj focus = getJavaFXFocusAsGenFile();
			if( focus == null ) {
				isEditing = false;
			}
			else if( null == focus.getEdit() ) {
				isEditing = false;
			}
		}
		if( javafxReferenceLookupRuleType != null ) {
			javafxReferenceLookupRuleType.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupToolSet != null ) {
			javafxReferenceLookupToolSet.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupScopeDef != null ) {
			javafxReferenceLookupScopeDef.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupGenDef != null ) {
			javafxReferenceLookupGenDef.setCustomDisable( ! isEditing );
		}
		if( javafxReferenceLookupProbe != null ) {
			javafxReferenceLookupProbe.setCustomDisable( ! isEditing );
		}
		if( javafxEditorItemId != null ) {
			javafxEditorItemId.setDisable( true );
		}
		if( javafxEditorName != null ) {
			javafxEditorName.setDisable( ! isEditing );
		}
		if( javafxEditorGelExecutableTenantId != null ) {
			javafxEditorGelExecutableTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorGelExecutableGelCacheId != null ) {
			javafxEditorGelExecutableGelCacheId.setDisable( ! isEditing );
		}
		if( javafxEditorGelExecutableId != null ) {
			javafxEditorGelExecutableId.setDisable( ! isEditing );
		}
		if( javafxEditorDefinedNear != null ) {
			javafxEditorDefinedNear.setDisable( ! isEditing );
		}
		if( javafxEditorBody != null ) {
			javafxEditorBody.setDisable( ! isEditing );
		}
		if( javafxEditorBodyTenantId != null ) {
			javafxEditorBodyTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorBodyGelCacheId != null ) {
			javafxEditorBodyGelCacheId.setDisable( ! isEditing );
		}
		if( javafxEditorBodyGelId != null ) {
			javafxEditorBodyGelId.setDisable( ! isEditing );
		}
		if( javafxEditorGenerateOnce != null ) {
			javafxEditorGenerateOnce.setDisable( ! isEditing );
		}
		if( javafxEditorSourceBundle != null ) {
			javafxEditorSourceBundle.setDisable( ! isEditing );
		}
		if( javafxEditorSourceBundleTenantId != null ) {
			javafxEditorSourceBundleTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorSourceBundleGelCacheId != null ) {
			javafxEditorSourceBundleGelCacheId.setDisable( ! isEditing );
		}
		if( javafxEditorSourceBundleGelId != null ) {
			javafxEditorSourceBundleGelId.setDisable( ! isEditing );
		}
		if( javafxEditorModuleName != null ) {
			javafxEditorModuleName.setDisable( ! isEditing );
		}
		if( javafxEditorModuleNameTenantId != null ) {
			javafxEditorModuleNameTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorModuleNameGelCacheId != null ) {
			javafxEditorModuleNameGelCacheId.setDisable( ! isEditing );
		}
		if( javafxEditorModuleNameGelId != null ) {
			javafxEditorModuleNameGelId.setDisable( ! isEditing );
		}
		if( javafxEditorBasePackageName != null ) {
			javafxEditorBasePackageName.setDisable( ! isEditing );
		}
		if( javafxEditorBasePackageTenantId != null ) {
			javafxEditorBasePackageTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorBasePackageGelCacheId != null ) {
			javafxEditorBasePackageGelCacheId.setDisable( ! isEditing );
		}
		if( javafxEditorBasePackageGelId != null ) {
			javafxEditorBasePackageGelId.setDisable( ! isEditing );
		}
		if( javafxEditorSubPackageName != null ) {
			javafxEditorSubPackageName.setDisable( ! isEditing );
		}
		if( javafxEditorSubPackageTenantId != null ) {
			javafxEditorSubPackageTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorSubPackageGelCacheId != null ) {
			javafxEditorSubPackageGelCacheId.setDisable( ! isEditing );
		}
		if( javafxEditorSubPackageGelId != null ) {
			javafxEditorSubPackageGelId.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionClassName != null ) {
			javafxEditorExpansionClassName.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionClassNameTenantId != null ) {
			javafxEditorExpansionClassNameTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionClassNameGelCacheId != null ) {
			javafxEditorExpansionClassNameGelCacheId.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionClassNameGelId != null ) {
			javafxEditorExpansionClassNameGelId.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionKeyName != null ) {
			javafxEditorExpansionKeyName.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionKeyNameTenantId != null ) {
			javafxEditorExpansionKeyNameTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionKeyNameGelCacheId != null ) {
			javafxEditorExpansionKeyNameGelCacheId.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionKeyNameGelId != null ) {
			javafxEditorExpansionKeyNameGelId.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionFileName != null ) {
			javafxEditorExpansionFileName.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionFileNameTenantId != null ) {
			javafxEditorExpansionFileNameTenantId.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionFileNameGelCacheId != null ) {
			javafxEditorExpansionFileNameGelCacheId.setDisable( ! isEditing );
		}
		if( javafxEditorExpansionFileNameGelId != null ) {
			javafxEditorExpansionFileNameGelId.setDisable( ! isEditing );
		}
	}
}
