/*
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodelcust.mssbamcf - MSS Code Factory 2.13 Custom Business Application GenKb Expansion Implementations And Engine
 *
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodelcust.mssbamcf - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Custom Business Application Model Code Fractal Implementation
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 3.1 Custom Business Application Model Code Fractal Implementation source code components are Licensed under the GiAI Ethical General Public License,
 *	Version 1.1 or later, or under a GiAI Ethical Commercial License purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arranging payment using Canadian legal currency transfer facilities, and receiving your customized Commercial License
 *	granting permission to extend and enhance the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Custom Business Application Model Code Fractal Implementation is an "ethical" project because all of the source code requires that users, developers,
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
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.busmodelcust.mssbamcf;

import java.math.*;
import java.text.*;
import java.util.*;

import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamobj.*;

public class MSSBamCFTableObj
{
	public MSSBamCFTableObj() {
	}

    public static List<ICFBamId16GenObj> getId16Generators( ICFBamTableObj tableDef )
    {
        List<ICFBamId16GenObj> list = new LinkedList<ICFBamId16GenObj>();
        Iterator<ICFBamValueObj> childrenColumns = tableDef.getOptionalComponentsColumns().iterator();
        while (childrenColumns.hasNext())
        {
            ICFBamAtomObj atomDef = null;
            ICFLibAnyObj colDef = childrenColumns.next();
            if (colDef instanceof ICFBamTableColObj)
            {
                atomDef = (ICFBamAtomObj)((ICFBamTableColObj)colDef).getRequiredParentDataType();
            }
            else if (colDef instanceof ICFBamAtomObj)
            {
                atomDef = (ICFBamAtomObj)colDef;
            }
            if (atomDef != null)
            {
                if (atomDef instanceof ICFBamId16GenObj)
                {
                    list.add((ICFBamId16GenObj)atomDef);
                }
            }
        }
        return (list);
    }

    public static List<ICFBamId32GenObj> getId32Generators(ICFBamTableObj tableDef)
    {
        List<ICFBamId32GenObj> list = new LinkedList<ICFBamId32GenObj>();
        Iterator<ICFBamValueObj> childrenColumns = tableDef.getOptionalComponentsColumns().iterator();
        while (childrenColumns.hasNext())
        {
            ICFBamAtomObj atomDef = null;
            ICFLibAnyObj colDef = childrenColumns.next();
            if (colDef instanceof ICFBamTableColObj)
            {
                atomDef = (ICFBamAtomObj)((ICFBamTableColObj)colDef).getRequiredParentDataType();
            }
            else if (colDef instanceof ICFBamAtomObj)
            {
                atomDef = (ICFBamAtomObj)colDef;
            }
            if (atomDef != null)
            {
                if (atomDef instanceof ICFBamId32GenObj)
                {
                    list.add((ICFBamId32GenObj)atomDef);
                }
            }
        }
        return (list);
    }

    public static List<ICFBamId64GenObj> getId64Generators(ICFBamTableObj tableDef)
    {
        List<ICFBamId64GenObj> list = new LinkedList<ICFBamId64GenObj>();
        Iterator<ICFBamValueObj> childrenColumns = tableDef.getOptionalComponentsColumns().iterator();
        while (childrenColumns.hasNext())
        {
            ICFBamAtomObj atomDef = null;
            ICFLibAnyObj colDef = childrenColumns.next();
            if (colDef instanceof ICFBamTableColObj)
            {
                atomDef = (ICFBamAtomObj)((ICFBamTableColObj)colDef).getRequiredParentDataType();
            }
            else if (colDef instanceof ICFBamAtomObj)
            {
                atomDef = (ICFBamAtomObj)colDef;
            }
            if (atomDef != null)
            {
                if (atomDef instanceof ICFBamId64GenObj)
                {
                    list.add((ICFBamId64GenObj)atomDef);
                }
            }
        }
        return (list);
    }

    public static List<ICFBamId16GenObj> getDispensedId16Generators(ICFBamTableObj tableDef)
    {
        List<ICFBamId16GenObj> list = new LinkedList<ICFBamId16GenObj>();
        Iterator<ICFBamId16GenObj> dispensed = tableDef.getSchema().getId16GenTableObj().readId16GenByDispIdx(tableDef.getRequiredTenantId(), tableDef.getRequiredId()).iterator();
        while (dispensed.hasNext())
        {
            list.add(dispensed.next());
        }
        return (list);
    }

    public static List<ICFBamId32GenObj> getDispensedId32Generators(ICFBamTableObj tableDef)
    {
        List<ICFBamId32GenObj> list = new LinkedList<ICFBamId32GenObj>();
        Iterator<ICFBamId32GenObj> dispensed = tableDef.getSchema().getId32GenTableObj().readId32GenByDispIdx(tableDef.getRequiredTenantId(), tableDef.getRequiredId()).iterator();
        while (dispensed.hasNext())
        {
            list.add(dispensed.next());
        }
        return (list);
    }

    public static List<ICFBamId64GenObj> getDispensedId64Generators(ICFBamTableObj tableDef)
    {
        List<ICFBamId64GenObj> list = new LinkedList<ICFBamId64GenObj>();
        Iterator<ICFBamId64GenObj> dispensed = tableDef.getSchema().getId64GenTableObj().readId64GenByDispIdx(tableDef.getRequiredTenantId(), tableDef.getRequiredId()).iterator();
        while (dispensed.hasNext())
        {
            list.add(dispensed.next());
        }
        return (list);
    }

    public static List<ICFBamRelationObj> getOnlyOwnerRelations( ICFBamTableObj tableDef )
    {
        ICFBamRelationObj relationDef = null;
        List<ICFBamRelationObj> list = new LinkedList<ICFBamRelationObj>();
        Iterator<ICFBamRelationObj> childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
        while (childrenRelations.hasNext()) {
            relationDef = childrenRelations.next();
            if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Owner ) {
                list.add(relationDef);
            }
        }

        ICFBamRelationObj superClass = getSuperClassRelation( tableDef );
        while( superClass != null ) {
        	tableDef = superClass.getRequiredLookupToTable();
            childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
            while (childrenRelations.hasNext()) {
                relationDef = childrenRelations.next();
                if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Owner ) {
                    list.add(relationDef);
                }
            }
        	superClass = getSuperClassRelation( tableDef );
        }

        childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
        while (childrenRelations.hasNext()) {
            relationDef = childrenRelations.next();
            if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Container ) {
                list.add(relationDef);
            }
        }

        superClass = getSuperClassRelation( tableDef );
        while( superClass != null ) {
        	tableDef = superClass.getRequiredLookupToTable();
            childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
            while (childrenRelations.hasNext()) {
                relationDef = childrenRelations.next();
                if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Container ) {
                    list.add(relationDef);
                }
            }
        	superClass = getSuperClassRelation( tableDef );
        }

        return (list);
    }

    public static List<ICFBamRelationObj> getContainerOwnerRelations( ICFBamTableObj tableDef )
    {
        ICFBamRelationObj relationDef = null;
        String relationTag = null;
        List<ICFBamRelationObj> list = new LinkedList<ICFBamRelationObj>();
        Iterator<ICFBamRelationObj> childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
        while (childrenRelations.hasNext()) {
            relationDef = childrenRelations.next();
            if( ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Owner )
             || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Parent )
             || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Container ) )
            {
                list.add(relationDef);
            }
        }

        ICFBamRelationObj superClass = getSuperClassRelation( tableDef );
        while( superClass != null ) {
        	tableDef = superClass.getRequiredLookupToTable();
            childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
            while (childrenRelations.hasNext()) {
                relationDef = childrenRelations.next();
                if( ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Owner )
                 || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Parent )
                 || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Container ) )
                {
                	list.add(relationDef);
                }
            }
        	superClass = getSuperClassRelation( tableDef );
        }

        return (list);
    }

    public static ICFBamRelationObj getContainerRelation(ICFBamTableObj tableDef)
    {
        ICFBamRelationObj relationDef;
        Iterator<ICFBamRelationObj> childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
        while (childrenRelations.hasNext()) {
            relationDef = childrenRelations.next();
            if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Container ) {
                return (relationDef);
            }
        }
        return (null);
    }

    public static ICFBamRelationObj getInheritedContainerRelation(ICFBamTableObj tableDef)
    {
    	ICFBamRelationObj inheritedContainerRelation = null;
        ICFBamRelationObj relationDef;
        Iterator<ICFBamRelationObj> childrenRelations;
    	while( ( inheritedContainerRelation == null ) && ( tableDef != null ) ) {
	        childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
	        while (childrenRelations.hasNext()) {
	            relationDef = childrenRelations.next();
	            if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Container ) {
            		return( relationDef );
	            }
	        }
	        relationDef = getSuperClassRelation( tableDef );
	        if( relationDef == null ) {
	        	tableDef = null;
	        }
	        else {
	        	tableDef = relationDef.getRequiredLookupToTable();
	        }
    	}
        return (null);
    }

    public static ICFBamRelationObj getOwnerRelation(ICFBamTableObj tableDef)
    {
        ICFBamRelationObj relationDef;
        Iterator<ICFBamRelationObj> childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
        while (childrenRelations.hasNext()) {
            relationDef = childrenRelations.next();
            if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Owner ) {
                return (relationDef);
            }
        }
        return (null);
    }

    public static ICFBamRelationObj getInheritedOwnerRelation(ICFBamTableObj tableDef)
    {
    	ICFBamRelationObj inheritedOwnerRelation = null;
        ICFBamRelationObj relationDef;
        Iterator<ICFBamRelationObj> childrenRelations;
    	while( ( inheritedOwnerRelation == null ) && ( tableDef != null ) ) {
	        childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
	        while (childrenRelations.hasNext()) {
	            relationDef = childrenRelations.next();
	            if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Owner ) {
            		return( relationDef );
	            }
	        }
	        relationDef = getSuperClassRelation( tableDef );
	        if( relationDef == null ) {
	        	tableDef = null;
	        }
	        else {
	        	tableDef = relationDef.getRequiredLookupToTable();
	        }
    	}
        return (null);
    }

    public static List<ICFBamRelationObj> getOwnerLookupRelations(ICFBamTableObj tableDef)
    {
        List<ICFBamRelationObj> list = new LinkedList<ICFBamRelationObj>();
        Iterator<ICFBamRelationObj> childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
        while (childrenRelations.hasNext())
        {
            ICFBamRelationObj relationDef = childrenRelations.next();
            if( ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Parent )
             || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Container )
             || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Lookup )
             || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Owner ) )
            {
                list.add(relationDef);
            }
        }
        return (list);
    }

    public static List<ICFBamRelationObj> getOwnerContainerNamedLookupChainRelations(ICFBamTableObj tableDef)
    {
        List<ICFBamRelationObj> list = new LinkedList<ICFBamRelationObj>();
        List<ICFBamChainObj> componentChains = tableDef.getOptionalComponentsChains();
        Iterator<ICFBamRelationObj> childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
        while (childrenRelations.hasNext()) {
            ICFBamRelationObj relationDef = childrenRelations.next();
            if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Superclass ) {
            	;
            }
            else if( ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Container )
             || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Owner )
             || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Container )
             || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Parent )
             || ( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Lookup ) )
            {
               list.add(relationDef);
            }
            else {
            	if( ! relationDef.getRequiredIsXsdContainer() ) {
	            	ICFBamIndexObj toIndex = relationDef.getRequiredLookupToIndex();
	            	if( toIndex.getRequiredIsUnique() ) {
	            		boolean referencedByChain = false;
	            		Iterator<ICFBamChainObj> iterChain = componentChains.iterator();
	            		while( ( ! referencedByChain ) && iterChain.hasNext() ) {
	            			ICFBamChainObj chain = iterChain.next();
	            			if( chain.getRequiredLookupPrevRel() == relationDef ) {
	            				referencedByChain = true;
	            			}
	            			else if( chain.getRequiredLookupNextRel() == relationDef ) {
	            				referencedByChain = true;
	            			}
	            		}
	            		if( referencedByChain ) {
	            			list.add( relationDef );
	            		}
	            		else {
			            	ICFBamTableObj toTable = relationDef.getRequiredLookupToTable();
			            	ICFBamIndexObj lookupIndex = toTable.getOptionalLookupLookupIndex();
			            	while( ( lookupIndex == null ) && ( toTable != null ) ) {
			            		ICFBamRelationObj superRelation = getSuperClassRelation( toTable );
			            		if( superRelation != null ) {
			            			toTable = superRelation.getRequiredLookupToTable();
				            		if( toTable != null ) {
				            			lookupIndex = toTable.getOptionalLookupLookupIndex();
				            		}
			            		}
			            		else {
			            			toTable = null;
			            		}
			            	}
			            	if( lookupIndex != null ) {
			            		list.add( relationDef );
			            	}
	            		}
	            	}
            	}
            }
        }
        return (list);
    }

    public static List<ICFBamAtomObj> getChildrenAtoms( ICFBamTableObj tableDef )
    {
        List<ICFBamAtomObj> list = new LinkedList<ICFBamAtomObj>();
        Iterator<ICFBamValueObj> childrenColumns = tableDef.getOptionalComponentsColumns().iterator();
        while (childrenColumns.hasNext())
        {
            ICFBamValueObj colDef = childrenColumns.next();
            if (colDef instanceof ICFBamAtomObj)
            {
                list.add( (ICFBamAtomObj)colDef);
            }
        }
        return (list);
    }

    public static ICFBamRelationObj getSuperClassRelation( ICFBamTableObj tableDef )
    {
        Iterator<ICFBamRelationObj> childrenRelations = tableDef.getOptionalComponentsRelation().iterator();
        while (childrenRelations.hasNext())
        {
            ICFBamRelationObj relationDef = childrenRelations.next();
            if( relationDef.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Superclass ) {
                return( relationDef );
            }
        }
        return (null);
    }

    public static List<ICFBamRelationObj> getSubClassRelations(ICFBamTableObj tableDef)
    {
        List<ICFBamRelationObj> list = new LinkedList<ICFBamRelationObj>();
        Iterator<ICFBamRelationObj> reverseRelations = tableDef.getOptionalChildrenReverseRelations().iterator();
        while (reverseRelations.hasNext())
        {
            ICFBamRelationObj reverseRelation = reverseRelations.next();
            if( reverseRelation.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Superclass ) {
                list.add(reverseRelation);
            }
        }
        return (list);
    }

    public static ICFBamIndexObj getPrimaryKeyIndex(ICFBamTableObj tableDef)
    {
        ICFBamIndexObj primaryIndex = tableDef.getOptionalLookupPrimaryIndex();
        return (primaryIndex);
    }

    public static List<ICFBamRelationObj> getFactoryOwnerRelations(ICFBamTableObj tableDef)
    {
        List<ICFBamRelationObj> list = new LinkedList<ICFBamRelationObj>();
        Iterator<ICFBamRelationObj> ownerRelations = getContainerOwnerRelations(tableDef).iterator();
        while (ownerRelations.hasNext())
        {
            // throw new NotImplementedException();
            ICFBamRelationObj ownerRelation = ownerRelations.next();
            if( ownerRelation.getRequiredRelationType() == ICFBamSchema.RelationTypeEnum.Superclass ) {
                list.add(ownerRelation);
            }
        }
        return (list);
    }

    public static List<ICFBamIndexObj> getInheritedIndexes(ICFBamTableObj tableDef)
    {
        List<ICFBamIndexObj> list = new LinkedList<ICFBamIndexObj>();
        ICFBamRelationObj superClassRelation = getSuperClassRelation(tableDef);
        if (superClassRelation != null)
        {
            Iterator<ICFBamIndexObj> superClassInheritedIndexes
                = getInheritedIndexes(superClassRelation.getRequiredLookupToTable()).iterator();
            while (superClassInheritedIndexes.hasNext())
            {
                list.add(superClassInheritedIndexes.next());
            }
            Iterator<ICFBamIndexObj> myIndexes
                = getChildrenIndexes( tableDef ).iterator();
            while( myIndexes.hasNext() )
            {
                list.add( myIndexes.next() );
            }
        }
        return (list);
    }

    public static List<ICFBamIndexObj> getChildrenIndexes(ICFBamTableObj tableDef)
    {
        Iterator<ICFBamIndexObj> iter = tableDef.getOptionalComponentsIndex().iterator();
        List<ICFBamIndexObj> list = new LinkedList<ICFBamIndexObj>();
        while( iter.hasNext() ) {
        	list.add( iter.next() );
        }
        return( list );
    }

    public static List<ICFBamRelationObj> getInheritedRelations(ICFBamTableObj tableDef)
    {
        List<ICFBamRelationObj> list = new LinkedList<ICFBamRelationObj>();
        ICFBamRelationObj superClassRelation = getSuperClassRelation(tableDef);
        if (superClassRelation != null)
        {
            Iterator<ICFBamRelationObj> superClassInheritedRelations
                = getInheritedRelations(superClassRelation.getRequiredLookupToTable()).iterator();
            while (superClassInheritedRelations.hasNext())
            {
                list.add(superClassInheritedRelations.next());
            }
            Iterator<ICFBamRelationObj> myRelations
                = getChildrenRelations(tableDef).iterator();
            while (myRelations.hasNext())
            {
                list.add(myRelations.next());
            }
        }
        return (list);
    }

    public static List<ICFBamRelationObj> getChildrenRelations(ICFBamTableObj tableDef)
    {
        List<ICFBamRelationObj> childrenRelations = new LinkedList<ICFBamRelationObj>();
        Collection<ICFBamRelationObj> cltn = tableDef.getOptionalComponentsRelation();
        Iterator<ICFBamRelationObj> iter = cltn.iterator();
        while( iter.hasNext() ) {
        	childrenRelations.add( iter.next() );
        }
        return (childrenRelations);
    }

    public static List<ICFBamValueObj> getTableIdGenerators(ICFBamTableObj tableDef)
    {
        List<ICFBamValueObj> list = new LinkedList<ICFBamValueObj>();
        Iterator<ICFBamId16GenObj> id16Generators = getId16Generators(tableDef).iterator();
        while (id16Generators.hasNext())
        {
            list.add(id16Generators.next());
        }
        Iterator<ICFBamId32GenObj> id32Generators = getId32Generators(tableDef).iterator();
        while (id32Generators.hasNext())
        {
            list.add(id32Generators.next());
        }
        Iterator<ICFBamId64GenObj> id64Generators = getId64Generators(tableDef).iterator();
        while (id64Generators.hasNext())
        {
            list.add(id64Generators.next());
        }
        return (list);
    }
}
