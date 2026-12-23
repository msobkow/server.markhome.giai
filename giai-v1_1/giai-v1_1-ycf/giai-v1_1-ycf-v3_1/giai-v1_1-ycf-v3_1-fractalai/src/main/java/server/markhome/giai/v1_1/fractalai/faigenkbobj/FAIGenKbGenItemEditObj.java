/*
 *	server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI 1.1 Yorkton Code Fractal 3.1 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients. Otherwise, this is a refactoring of the 2.13 code base.
 *	When this version runs successfully and is ready to take over, the old 2.13 code base will be decommissioned.
 *
 *	The initial refactoring and rework of the old CFCore code sees it becoming the fractalai module, with all of the member classes predictably using "FAI" in their
 *	names to distinguish themselves from other code modules when in use by programmers and system implementations base on the new services available.  Only the essence
 *	of CFCore will remain in the logic of how Contexts are constructed in nested call stacks of ScopeDef references and relies on the combination of the name, the table
 *	interface of the current GenDef, and the table interface of the scoping ScopeDef to search for matching invocation candidates during processing of the system.  This
 *	core code will see a bit of modification with the use of an "expects" feature for the GenItem implementations that specify what kind of GenRule is expected by the item
 *	and how to process that particular type of GenItem when encountered.  This in turn will be used to implement a revisioning of the "switch" operative that filters the
 *	candidates found by the possible supported expects clauses, complaining if none of the expects clauses matches the data, and using the expects handler for that
 *	category of information to process the expansion of the switch operative. As the expansion is itself a compiled GelItem or GelItemSequence, it can implement whatever
 *	logic you like. I'm thinking of a highly specialized type of switch statement in the future GEL syntax:
 *
 *		switch Verb case ValueOrNameOfVerbToEvaluate minconfidence m maxcondidence x VerbToFire [case ...] [default VerbToFire]
 *
 *	Similarly, the other common GEL expansion constructs will be enhanced with confidence evaluation:
 *
 *		reference minconfidence m maxconfidence x EvalReferenceVerb nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 EvalReferenceVerb2 [default EvalReferenceVerbDefault]
 *
 *	Generally embedded confidence specifications on individual rules will evaluate the confidence of the current GenDef as specified by the confidence evaluation
 *	specifications for the GenDef in the system. If there is a confidence calculation specified for the rule itself, that value is considered when deciding which
 *	case(s) to fire, and if not, the default confidence calculations for the GenDef's Oid are evaluated to decide which case(s) to fire. Note that at least one of
 *	minconfidence and maxconfidence must be specified in all cases, that minconfidence must be less than or equal to maxconfidence, and that the system groups the
 *	confidence cases by minconfidence, sub-sorted by maxconfidence, and evaluates any qualified expansion firings in that sequence of operation. There is no longer
 *	going to be a presumption of only firing one expansion in response to a rule being triggered.  Personally, I think this is the most powerful Guided Intelligence
 *	Architecture Implementation feature to ever be added since the concept of CFCore was initially proven viable, and, once suitably tuned, highly performant.
 *
 *		minconfidence m maxconfidence x VerbToFire nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 VerbToFire2 [default VerbToFireDefault]
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services is an "ethical" project because all of the source code requires that users, developers,
 *	integrators, or distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme
 *	Court of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make
 *	political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the
 *	GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights.
 *	Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkb.*;

public class CFGenKbGenItemEditObj
	implements ICFGenKbGenItemEditObj
{
	protected ICFGenKbGenItemObj orig;
	protected CFGenKbGenItemBuff buff;
	protected ICFGenKbTenantObj requiredOwnerTenant;
	protected ICFGenKbRuleCartObj requiredContainerCartridge;
	protected ICFGenKbRuleTypeObj requiredLookupRuleType;
	protected ICFGenKbToolSetObj requiredLookupToolSet;
	protected ICFGenKbDefClassObj optionalLookupScopeDef;
	protected ICFGenKbDefClassObj requiredLookupGenDef;
	protected ICFGenKbGelExecutableObj optionalComponentsGelExec;
	protected ICFGenKbGenItemObj optionalLookupProbe;

	public CFGenKbGenItemEditObj( ICFGenKbGenItemObj argOrig ) {
		orig = argOrig;
		getBuff();
		CFGenKbGenItemBuff origBuff = orig.getBuff();
		buff.set( origBuff );
		requiredOwnerTenant = null;
		requiredContainerCartridge = null;
		requiredLookupRuleType = null;
		requiredLookupToolSet = null;
		optionalLookupScopeDef = null;
		requiredLookupGenDef = null;
		optionalLookupProbe = null;
	}

	public String getClassCode() {
		return( CFGenKbGenItemObj.CLASS_CODE );
	}

	public String getGenDefName() {
		return( "GenItem" );
	}

	public ICFLibAnyObj getScope() {
		ICFGenKbRuleCartObj scope = getRequiredContainerCartridge();
		return( scope );
	}

	public ICFLibAnyObj getObjScope() {
		ICFGenKbRuleCartObj scope = getRequiredContainerCartridge();
		return( scope );
	}

	public String getObjName() {
		String objName;
		objName = getRequiredName();
		return( objName );
	}

	public ICFLibAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFLibAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof ICFGenKbClusterObj ) {
					break;
				}
				else if( container instanceof ICFGenKbTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof ICFGenKbClusterObj ) {
					break;
				}
				else if( container instanceof ICFGenKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	public ICFLibAnyObj getNamedObject( Class qualifyingClass, String objName ) {
		ICFLibAnyObj topContainer = getObjQualifier( qualifyingClass );
		if( topContainer == null ) {
			return( null );
		}
		ICFLibAnyObj namedObject = topContainer.getNamedObject( objName );
		return( namedObject );
	}

	public ICFLibAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFLibAnyObj subObj = null;
		ICFLibAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFLibAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof ICFGenKbClusterObj ) {
				container = null;
			}
			else if( container instanceof ICFGenKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	public String getObjFullName() {
		String fullName = getObjName();
		ICFLibAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof ICFGenKbClusterObj ) {
				container = null;
			}
			else if( container instanceof ICFGenKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				fullName = containerName + "." + fullName;
				container = container.getObjScope();
			}
		}
		return( fullName );
	}

	public ICFGenKbGenItemObj realise() {
		// We realise this so that it's buffer will get copied to orig during realization
		ICFGenKbGenItemObj retobj = getSchema().getGenItemTableObj().realiseGenItem( (ICFGenKbGenItemObj)this );
		return( retobj );
	}

	public void forget() {
		getOrigAsGenItem().forget();
	}

	public ICFGenKbGenItemObj read() {
		ICFGenKbGenItemObj retval = getOrigAsGenItem().read();
		if( retval != orig ) {
			throw new CFLibUsageException( getClass(),
				"read",
				"retval != orig" );
		}
		copyOrigToBuff();
		return( retval );
	}

	public ICFGenKbGenItemObj read( boolean forceRead ) {
		ICFGenKbGenItemObj retval = getOrigAsGenItem().read( forceRead );
		if( retval != orig ) {
			throw new CFLibUsageException( getClass(),
				"read",
				"retval != orig" );
		}
		copyOrigToBuff();
		return( retval );
	}

	public ICFGenKbGenItemObj create() {
		copyBuffToOrig();
		ICFGenKbGenItemObj retobj = ((ICFGenKbSchemaObj)getOrigAsGenItem().getSchema()).getGenItemTableObj().createGenItem( getOrigAsGenItem() );
		if( retobj == getOrigAsGenItem() ) {
			copyOrigToBuff();
		}
		return( retobj );
	}

	public CFGenKbGenItemEditObj update() {
		getSchema().getGenItemTableObj().updateGenItem( (ICFGenKbGenItemObj)this );
		return( null );
	}

	public CFGenKbGenItemEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFLibUsageException( getClass(), "delete", "Cannot delete a new instance" );
		}
		getSchema().getGenItemTableObj().deleteGenItem( getOrigAsGenItem() );
		return( null );
	}

	public ICFGenKbGenItemTableObj getGenItemTable() {
		return( orig.getSchema().getGenItemTableObj() );
	}

	public ICFGenKbGenItemEditObj getEdit() {
		return( (ICFGenKbGenItemEditObj)this );
	}

	public ICFGenKbGenItemEditObj getEditAsGenItem() {
		return( (ICFGenKbGenItemEditObj)this );
	}

	public ICFGenKbGenItemEditObj beginEdit() {
		throw new CFLibUsageException( getClass(), "beginEdit", "Cannot edit an edition" );
	}

	public void endEdit() {
		orig.endEdit();
	}

	public ICFGenKbGenItemObj getOrig() {
		return( orig );
	}

	public ICFGenKbGenItemObj getOrigAsGenItem() {
		return( (ICFGenKbGenItemObj)orig );
	}

	public ICFGenKbSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	public CFGenKbGenItemBuff getBuff() {
		if( buff == null ) {
			buff = ((ICFGenKbSchema)getOrigAsGenItem().getSchema().getBackingStore()).getFactoryGenItem().newBuff();
			buff.set( orig.getBuff() );
		}
		return( buff );
	}

	public void setBuff( CFGenKbGenItemBuff value ) {
		if( buff != value ) {
			buff = value;
			requiredOwnerTenant = null;
			requiredContainerCartridge = null;
			requiredLookupRuleType = null;
			requiredLookupToolSet = null;
			optionalLookupScopeDef = null;
			requiredLookupGenDef = null;
			optionalLookupProbe = null;
		}
	}

	public CFGenKbGenItemBuff getGenItemBuff() {
		return( (CFGenKbGenItemBuff)getBuff() );
	}

	public CFGenKbGenItemPKey getPKey() {
		return( orig.getPKey() );
	}

	public void setPKey( CFGenKbGenItemPKey value ) {
		orig.setPKey( value );
		copyPKeyToBuff();
	}

	public boolean getIsNew() {
		return( orig.getIsNew() );
	}

	public void setIsNew( boolean value ) {
		orig.setIsNew( value );
	}

	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	public long getRequiredCartridgeId() {
		return( getPKey().getRequiredCartridgeId() );
	}

	public long getRequiredItemId() {
		return( getPKey().getRequiredItemId() );
	}

	public short getRequiredRuleTypeId() {
		return( getGenItemBuff().getRequiredRuleTypeId() );
	}

	public String getRequiredName() {
		return( getGenItemBuff().getRequiredName() );
	}

	public void setRequiredName( String value ) {
		if( getGenItemBuff().getRequiredName() != value ) {
			getGenItemBuff().setRequiredName( value );
		}
	}

	public short getRequiredToolSetId() {
		return( getGenItemBuff().getRequiredToolSetId() );
	}

	public Short getOptionalScopeDefId() {
		return( getGenItemBuff().getOptionalScopeDefId() );
	}

	public short getRequiredGenDefId() {
		return( getGenItemBuff().getRequiredGenDefId() );
	}

	public Long getOptionalGelExecutableTenantId() {
		return( getGenItemBuff().getOptionalGelExecutableTenantId() );
	}

	public Long getOptionalGelExecutableGelCacheId() {
		return( getGenItemBuff().getOptionalGelExecutableGelCacheId() );
	}

	public Long getOptionalGelExecutableId() {
		return( getGenItemBuff().getOptionalGelExecutableId() );
	}

	public Long getOptionalProbeTenantId() {
		return( getGenItemBuff().getOptionalProbeTenantId() );
	}

	public Long getOptionalProbeCartridgeId() {
		return( getGenItemBuff().getOptionalProbeCartridgeId() );
	}

	public Long getOptionalProbeGenItemId() {
		return( getGenItemBuff().getOptionalProbeGenItemId() );
	}

	public ICFGenKbTenantObj getRequiredOwnerTenant() {
		return( getRequiredOwnerTenant( false ) );
	}

	public ICFGenKbTenantObj getRequiredOwnerTenant( boolean forceRead ) {
		if( forceRead || ( requiredOwnerTenant == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				ICFGenKbTenantObj obj = ((ICFGenKbSchemaObj)getOrigAsGenItem().getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId() );
				requiredOwnerTenant = obj;
			}
		}
		return( requiredOwnerTenant );
	}

	public void setRequiredOwnerTenant( ICFGenKbTenantObj value ) {
			if( buff == null ) {
				getGenItemBuff();
			}
			if( value != null ) {
				getPKey().setRequiredTenantId( value.getRequiredId() );
				getGenItemBuff().setRequiredTenantId( value.getRequiredId() );
			}
			requiredOwnerTenant = value;
	}

	public ICFGenKbRuleCartObj getRequiredContainerCartridge() {
		return( getRequiredContainerCartridge( false ) );
	}

	public ICFGenKbRuleCartObj getRequiredContainerCartridge( boolean forceRead ) {
		if( forceRead || ( requiredContainerCartridge == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				ICFGenKbRuleCartObj obj = ((ICFGenKbSchemaObj)getOrigAsGenItem().getSchema()).getRuleCartTableObj().readRuleCartByIdIdx( getPKey().getRequiredTenantId(),
					getPKey().getRequiredCartridgeId() );
				requiredContainerCartridge = obj;
				if( obj != null ) {
					getGenItemBuff().setRequiredTenantId( obj.getRequiredTenantId() );
					getGenItemBuff().setRequiredCartridgeId( obj.getRequiredId() );
					requiredContainerCartridge = obj;
				}
			}
		}
		return( requiredContainerCartridge );
	}

	public void setRequiredContainerCartridge( ICFGenKbRuleCartObj value ) {
			if( buff == null ) {
				getGenItemBuff();
			}
			if( value != null ) {
				getPKey().setRequiredTenantId( value.getRequiredTenantId() );
				getGenItemBuff().setRequiredTenantId( value.getRequiredTenantId() );
				getPKey().setRequiredCartridgeId( value.getRequiredId() );
				getGenItemBuff().setRequiredCartridgeId( value.getRequiredId() );
			}
			requiredContainerCartridge = value;
	}

	public ICFGenKbRuleTypeObj getRequiredLookupRuleType() {
		return( getRequiredLookupRuleType( false ) );
	}

	public ICFGenKbRuleTypeObj getRequiredLookupRuleType( boolean forceRead ) {
		if( forceRead || ( requiredLookupRuleType == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				ICFGenKbRuleTypeObj obj = ((ICFGenKbSchemaObj)getOrigAsGenItem().getSchema()).getRuleTypeTableObj().readRuleTypeByIdIdx( getGenItemBuff().getRequiredRuleTypeId() );
				requiredLookupRuleType = obj;
			}
		}
		return( requiredLookupRuleType );
	}

	public void setRequiredLookupRuleType( ICFGenKbRuleTypeObj value ) {
			if( buff == null ) {
				getGenItemBuff();
			}
			if( value != null ) {
				getGenItemBuff().setRequiredRuleTypeId( value.getRequiredId() );
			}
			else {
			}
			requiredLookupRuleType = value;
	}

	public ICFGenKbToolSetObj getRequiredLookupToolSet() {
		return( getRequiredLookupToolSet( false ) );
	}

	public ICFGenKbToolSetObj getRequiredLookupToolSet( boolean forceRead ) {
		if( forceRead || ( requiredLookupToolSet == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				ICFGenKbToolSetObj obj = ((ICFGenKbSchemaObj)getOrigAsGenItem().getSchema()).getToolSetTableObj().readToolSetByIdIdx( getGenItemBuff().getRequiredToolSetId() );
				requiredLookupToolSet = obj;
			}
		}
		return( requiredLookupToolSet );
	}

	public void setRequiredLookupToolSet( ICFGenKbToolSetObj value ) {
			if( buff == null ) {
				getGenItemBuff();
			}
			if( value != null ) {
				getGenItemBuff().setRequiredToolSetId( value.getRequiredId() );
			}
			else {
			}
			requiredLookupToolSet = value;
	}

	public ICFGenKbDefClassObj getOptionalLookupScopeDef() {
		return( getOptionalLookupScopeDef( false ) );
	}

	public ICFGenKbDefClassObj getOptionalLookupScopeDef( boolean forceRead ) {
		if( forceRead || ( optionalLookupScopeDef == null ) ) {
			boolean anyMissing = false;
			if( getGenItemBuff().getOptionalScopeDefId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbDefClassObj obj = ((ICFGenKbSchemaObj)getOrigAsGenItem().getSchema()).getDefClassTableObj().readDefClassByIdIdx( getGenItemBuff().getOptionalScopeDefId() );
				optionalLookupScopeDef = obj;
			}
		}
		return( optionalLookupScopeDef );
	}

	public void setOptionalLookupScopeDef( ICFGenKbDefClassObj value ) {
			if( buff == null ) {
				getGenItemBuff();
			}
			if( value != null ) {
				getGenItemBuff().setOptionalScopeDefId( value.getRequiredId() );
			}
			else {
				getGenItemBuff().setOptionalScopeDefId( null );
			}
			optionalLookupScopeDef = value;
	}

	public ICFGenKbDefClassObj getRequiredLookupGenDef() {
		return( getRequiredLookupGenDef( false ) );
	}

	public ICFGenKbDefClassObj getRequiredLookupGenDef( boolean forceRead ) {
		if( forceRead || ( requiredLookupGenDef == null ) ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				ICFGenKbDefClassObj obj = ((ICFGenKbSchemaObj)getOrigAsGenItem().getSchema()).getDefClassTableObj().readDefClassByIdIdx( getGenItemBuff().getRequiredGenDefId() );
				requiredLookupGenDef = obj;
			}
		}
		return( requiredLookupGenDef );
	}

	public void setRequiredLookupGenDef( ICFGenKbDefClassObj value ) {
			if( buff == null ) {
				getGenItemBuff();
			}
			if( value != null ) {
				getGenItemBuff().setRequiredGenDefId( value.getRequiredId() );
			}
			else {
			}
			requiredLookupGenDef = value;
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsGelExec() {
		return( getOptionalComponentsGelExec( false ) );
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsGelExec( boolean forceRead ) {
		if( forceRead || ( optionalComponentsGelExec == null ) ) {
			boolean anyMissing = false;
			if( getGenItemBuff().getOptionalGelExecutableTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenItemBuff().getOptionalGelExecutableGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenItemBuff().getOptionalGelExecutableId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelExecutableObj obj = ((ICFGenKbSchemaObj)getOrigAsGenItem().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenItemBuff().getOptionalGelExecutableTenantId(),
					getGenItemBuff().getOptionalGelExecutableGelCacheId(),
					getGenItemBuff().getOptionalGelExecutableId() );
				optionalComponentsGelExec = obj;
			}
		}
		return( optionalComponentsGelExec );
	}

	public void setOptionalComponentsGelExec( ICFGenKbGelExecutableObj value ) {
			if( buff == null ) {
				getGenItemBuff();
			}
			if( value != null ) {
				getGenItemBuff().setOptionalGelExecutableTenantId( value.getRequiredTenantId() );
				getGenItemBuff().setOptionalGelExecutableGelCacheId( value.getRequiredGelCacheId() );
				getGenItemBuff().setOptionalGelExecutableId( value.getRequiredGelInstId() );
			}
			else {
				getGenItemBuff().setOptionalGelExecutableTenantId( null );
				getGenItemBuff().setOptionalGelExecutableGelCacheId( null );
				getGenItemBuff().setOptionalGelExecutableId( null );
			}
			optionalComponentsGelExec = value;
	}

	public ICFGenKbGenItemObj getOptionalLookupProbe() {
		return( getOptionalLookupProbe( false ) );
	}

	public ICFGenKbGenItemObj getOptionalLookupProbe( boolean forceRead ) {
		if( forceRead || ( optionalLookupProbe == null ) ) {
			boolean anyMissing = false;
			if( getGenItemBuff().getOptionalProbeTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenItemBuff().getOptionalProbeCartridgeId() == null ) {
				anyMissing = true;
			}
			if( getGenItemBuff().getOptionalProbeGenItemId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGenItemObj obj = ((ICFGenKbSchemaObj)getOrigAsGenItem().getSchema()).getGenItemTableObj().readGenItemByItemIdIdx( getGenItemBuff().getOptionalProbeTenantId(),
					getGenItemBuff().getOptionalProbeCartridgeId(),
					getGenItemBuff().getOptionalProbeGenItemId() );
				optionalLookupProbe = obj;
			}
		}
		return( optionalLookupProbe );
	}

	public void setOptionalLookupProbe( ICFGenKbGenItemObj value ) {
			if( buff == null ) {
				getGenItemBuff();
			}
			if( value != null ) {
				getGenItemBuff().setOptionalProbeTenantId( value.getRequiredTenantId() );
				getGenItemBuff().setOptionalProbeCartridgeId( value.getRequiredCartridgeId() );
				getGenItemBuff().setOptionalProbeGenItemId( value.getRequiredItemId() );
			}
			else {
				getGenItemBuff().setOptionalProbeTenantId( null );
				getGenItemBuff().setOptionalProbeCartridgeId( null );
				getGenItemBuff().setOptionalProbeGenItemId( null );
			}
			optionalLookupProbe = value;
	}

	public void copyPKeyToBuff() {
		buff.setRequiredTenantId( getPKey().getRequiredTenantId() );
		buff.setRequiredCartridgeId( getPKey().getRequiredCartridgeId() );
		buff.setRequiredItemId( getPKey().getRequiredItemId() );
	}

	public void copyBuffToPKey() {
		getPKey().setClassCode( buff.getClassCode() );
		getPKey().setRequiredTenantId( buff.getRequiredTenantId() );
		getPKey().setRequiredCartridgeId( buff.getRequiredCartridgeId() );
		getPKey().setRequiredItemId( buff.getRequiredItemId() );
	}

	public void copyBuffToOrig() {
		CFGenKbGenItemBuff origBuff = getOrigAsGenItem().getGenItemBuff();
		CFGenKbGenItemBuff myBuff = getGenItemBuff();
		origBuff.set( myBuff );
	}

	public void copyOrigToBuff() {
		CFGenKbGenItemBuff origBuff = getOrigAsGenItem().getGenItemBuff();
		CFGenKbGenItemBuff myBuff = getGenItemBuff();
		myBuff.set( origBuff );
	}
}fcgenkbobj;
