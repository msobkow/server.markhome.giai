// Description: Java 25 JavaFX Attribute Pane implementation for GenTrunc.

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
 *	GiKbJavaFXGenTruncAttrPane JavaFX Attribute Pane implementation
 *	for GenTrunc.
 */
public class GiKbJavaFXGenTruncAttrPane
extends CFGridPane
implements IGiKbJavaFXGenTruncPaneCommon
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
				IGiKbGenTruncObj cur = getJavaFXFocusAsGenTrunc();
				if( cur != null ) {
					IGiKbGenTruncEditObj editObj = (IGiKbGenTruncEditObj)cur.getEdit();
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
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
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
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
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
				IGiKbGenTruncObj cur = getJavaFXFocusAsGenTrunc();
				if( cur != null ) {
					IGiKbGenTruncEditObj editObj = (IGiKbGenTruncEditObj)cur.getEdit();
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
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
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
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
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
				IGiKbGenTruncObj cur = getJavaFXFocusAsGenTrunc();
				if( cur != null ) {
					IGiKbGenTruncEditObj editObj = (IGiKbGenTruncEditObj)cur.getEdit();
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
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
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
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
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
				IGiKbGenTruncObj cur = getJavaFXFocusAsGenTrunc();
				if( cur != null ) {
					IGiKbGenTruncEditObj editObj = (IGiKbGenTruncEditObj)cur.getEdit();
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
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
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
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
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
				IGiKbGenTruncObj cur = getJavaFXFocusAsGenTrunc();
				if( cur != null ) {
					IGiKbGenTruncEditObj editObj = (IGiKbGenTruncEditObj)cur.getEdit();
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
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
			IGiKbGenItemObj referencedObj = (IGiKbGenItemObj)javafxReferenceLookupProbe.getReferencedObject();
			java.util.List<IGiKbGenItemObj> listOfGenItem = null;
			Collection<IGiKbGenItemObj> cltn = null;
			CFBorderPane form = javafxSchema.getGenItemFactory().newPickerForm( cfFormManager, referencedObj, null, cltn, new CallbackProbeChosen() );
			((IGiKbJavaFXGenItemPaneCommon)form).setPaneMode( CFPane.PaneMode.View );
			cfFormManager.pushForm( form );
		}

		public void view( ICFLibAnyObj value ) {
			final String S_ProcName = "actionPerformed";
			IGiKbGenTruncObj focus = getEffJavaFXFocus();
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

	protected class TruncateAtCFLabel
		extends CFLabel
	{
		public TruncateAtCFLabel() {
			super();
			setText(Inz.s("gikb.javafx.GenTrunc.AttrPane.TruncateAt.EffLabel"));
		}
	}

	protected class TruncateAtEditor
		extends CFInt32Editor
	{
		public TruncateAtEditor() {
			super();
			setMinValue( IGiKbGenTrunc.TRUNCATEAT_MIN_VALUE );
			setMaxValue( IGiKbGenTrunc.TRUNCATEAT_MAX_VALUE );
			setFieldNameInzTag( "gikb.javafx.GenTrunc.AttrPane.TruncateAt.EffLabel" );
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
	protected TruncateAtCFLabel javafxLabelTruncateAt = null;
	protected TruncateAtEditor javafxEditorTruncateAt = null;

	public GiKbJavaFXGenTruncAttrPane( ICFFormManager formManager, IGiKbJavaFXSchema argSchema, IGiKbGenTruncObj argFocus ) {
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
		setJavaFXFocusAsGenTrunc( argFocus );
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

		label = getJavaFXLabelTruncateAt();
		setHalignment( label, HPos.LEFT );
		setValignment( label, VPos.BOTTOM );
		add( label, 0, gridRow );
		gridRow ++;

		ctrl = getJavaFXEditorTruncateAt();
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
		if( ( value == null ) || ( value instanceof IGiKbGenTruncObj ) ) {
			super.setJavaFXFocus( value );
		}
		else {
			throw IYCFUnsupportedClassException.getService().getInstance( getClass(),
				S_ProcName,
				"value",
				value,
				"IGiKbGenTruncObj" );
		}
		populateFields();
		adjustComponentEnableStates();
	}

	public IGiKbGenTruncObj getJavaFXFocusAsGenTrunc() {
		return( (IGiKbGenTruncObj)getJavaFXFocus() );
	}

	public void setJavaFXFocusAsGenTrunc( IGiKbGenTruncObj value ) {
		setJavaFXFocus( value );
	}

	public IGiKbGenTruncObj getEffJavaFXFocus() {
		IGiKbGenTruncObj eff = (IGiKbGenTruncObj)getJavaFXFocus();
		if( eff != null ) {
			if( null != eff.getEdit() ) {
				eff = (IGiKbGenTruncObj)eff.getEdit();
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

	public TruncateAtCFLabel getJavaFXLabelTruncateAt() {
		if( javafxLabelTruncateAt == null ) {
			javafxLabelTruncateAt = new TruncateAtCFLabel();
		}
		return( javafxLabelTruncateAt );
	}

	public void setJavaFXLabelTruncateAt( TruncateAtCFLabel value ) {
		javafxLabelTruncateAt = value;
	}

	public TruncateAtEditor getJavaFXEditorTruncateAt() {
		if( javafxEditorTruncateAt == null ) {
			javafxEditorTruncateAt = new TruncateAtEditor();
		}
		return( javafxEditorTruncateAt );
	}

	public void setJavaFXEditorTruncateAt( TruncateAtEditor value ) {
		javafxEditorTruncateAt = value;
	}

	public void populateFields()
	{
		IGiKbGenTruncObj popObj = getEffJavaFXFocus();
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
			getJavaFXEditorTruncateAt().setInt32Value( null );
		}
		else {
			getJavaFXEditorTruncateAt().setInt32Value( popObj.getRequiredTruncateAt() );
		}
	}

	public void postFields()
	{
		final String S_ProcName = "postFields";
		IGiKbGenTruncObj focus = getJavaFXFocusAsGenTrunc();
		IGiKbGenTruncEditObj editObj;
		if( focus != null ) {
			editObj = (IGiKbGenTruncEditObj)(focus.getEdit());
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

		editObj.setRequiredTruncateAt( getJavaFXEditorTruncateAt().getInt32Value() );
	}

	public void setPaneMode( CFPane.PaneMode value ) {
		final String S_ProcName = "setPaneMode";
		CFPane.PaneMode oldValue = getPaneMode();
		if( oldValue == value ) {
			return;
		}
		IGiKbGenTruncObj focus = getJavaFXFocusAsGenTrunc();
		if( ( value != CFPane.PaneMode.Unknown ) && ( value != CFPane.PaneMode.View ) ) {
			if( focus == null ) {
				throw IYCFNullArgumentException.getService().getInstance( getClass(),
					S_ProcName,
					0,
					"javaFXFocus" );
			}
		}
		IGiKbGenTruncEditObj editObj;
		if( focus != null ) {
			editObj  = (IGiKbGenTruncEditObj)focus.getEdit();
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
								editObj = (IGiKbGenTruncEditObj)focus.beginEdit();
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
							editObj = (IGiKbGenTruncEditObj)focus.beginEdit();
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
							editObj = (IGiKbGenTruncEditObj)focus.beginEdit();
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
							editObj = (IGiKbGenTruncEditObj)focus.beginEdit();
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
						focus = (IGiKbGenTruncObj)editObj.create();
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
								editObj = (IGiKbGenTruncEditObj)focus.beginEdit();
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
								editObj = (IGiKbGenTruncEditObj)focus.beginEdit();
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
							editObj = (IGiKbGenTruncEditObj)focus.beginEdit();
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
			IGiKbGenTruncObj focus = getJavaFXFocusAsGenTrunc();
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
		if( javafxEditorTruncateAt != null ) {
			javafxEditorTruncateAt.setDisable( ! isEditing );
		}
	}
}
